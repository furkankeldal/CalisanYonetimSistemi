package com.example.CalisanYonetimSistemi.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CalisanYonetimSistemi.dto.CalisanRequestDto;
import com.example.CalisanYonetimSistemi.dto.CalisanResponseDto;
import com.example.CalisanYonetimSistemi.dto.ToplamMaasDto;
import com.example.CalisanYonetimSistemi.exception.CalisanBulunamadiException;
import com.example.CalisanYonetimSistemi.exception.DepartmanBulunamadiException;
import com.example.CalisanYonetimSistemi.model.Calisan;
import com.example.CalisanYonetimSistemi.repository.CalisanRepository;
import com.example.CalisanYonetimSistemi.service.CalisanService;

@Service
public class CalisanServiceImpl implements CalisanService{
	
	@Autowired
	private CalisanRepository calisanRepository;

	@Override
	public CalisanResponseDto createEmployee(CalisanRequestDto dto) {
		Calisan calisan=new Calisan();
		calisan.setName(dto.getName());
		calisan.setSurname(dto.getSurname());
		calisan.setDepartment(dto.getDepartment());
		calisan.setMaas(dto.getMaas());
		
		return toResponse(calisanRepository.save(calisan));
	}

	@Override
	public CalisanResponseDto getByIdEmployee(Long id) {
	//	return calisanRepository.findById(id)
	//			.map(this::toResponse)
	//			.orElseThrow(()-> new CalisanBulunamadiException("Calisan bulunamadı:"+id));
	//}
		   try {
	            
	            Calisan calisan = calisanRepository.findById(id)
	                    .orElseThrow(() -> new RuntimeException("Database hatası!"));
	            return toResponse(calisan);
	        } catch (Exception e) {
	           
	            throw new CalisanBulunamadiException("Çalışan bulunamadı: " + id, e);
	        }
	    }
		
		
		
	@Override
	public List<CalisanResponseDto> getAllEmployees() {
		return  calisanRepository.findAll()
				.stream().map(this::toResponse)
				.collect(Collectors.toList());
	}

	@Override
	public List<CalisanResponseDto> getByDepartment(String department) {
		List<Calisan> calisanlar = calisanRepository.findByDepartment(department);
		if(calisanlar.isEmpty()) {
			throw new DepartmanBulunamadiException("Departman bulunamadı: " + department);
		}
		
		
		return calisanRepository.findByDepartment(department)
				.stream().map(this::toResponse)
				.collect(Collectors.toList());
	}
	@Override
	public List<CalisanResponseDto> getCalisanByName(String name){
		List<Calisan> calisanlar = calisanRepository.findByNameContainingIgnoreCase(name);
		if (calisanlar.isEmpty()) {
			throw new CalisanBulunamadiException("Çalışan bulunamadı: "  +name);
		}
		
		return calisanRepository.findByNameContainingIgnoreCase(name)
				.stream().map(this::toResponse)
				.collect(Collectors.toList());
	}
	

	@Override
	public CalisanResponseDto updateCalisan(Long id, CalisanRequestDto dto) {
		Calisan calisan= calisanRepository.findById(id)
				.orElseThrow(() -> new CalisanBulunamadiException("Çalışan bulunamadı:" +id));
		calisan.setName(dto.getName());
		calisan.setSurname(dto.getSurname());
		calisan.setDepartment(dto.getDepartment());
		calisan.setMaas(dto.getMaas());
		return  toResponse(calisanRepository.save(calisan));
	}

	@Override
	public CalisanResponseDto updateMaas(Long id, Long yeniMaas) {
		Calisan calisan= calisanRepository.findById(id)
				.orElseThrow(() -> new CalisanBulunamadiException("Çalışan bulunamadı:"+id));
		calisan.setMaas(yeniMaas);
		return toResponse(calisanRepository.save(calisan));
	}

	@Override
	public CalisanResponseDto updateDepartment(Long id, String yeniDepartment) {
		Calisan calisan= calisanRepository.findById(id)
				.orElseThrow(() -> new CalisanBulunamadiException("Çalışan bulunamdı:" +id));
		calisan.setDepartment(yeniDepartment);
		return toResponse(calisanRepository.save(calisan));
	}

	@Override
	public void deleteCalisan(Long id) {
		if(!calisanRepository.existsById(id)) {
			throw new CalisanBulunamadiException("Çalışan bulunamadı:"+id);
			
		}
		calisanRepository.deleteById(id);
		
	}

	@Override
	public ToplamMaasDto toplamMaas() {
		Long toplam = calisanRepository.findAll().stream()
				.mapToLong(c -> c.getMaas()==null ? 0 : c.getMaas())
				.sum();
		return new ToplamMaasDto(toplam);
	}
	
	 private CalisanResponseDto toResponse(Calisan calisan) {
	        return new CalisanResponseDto(
	                calisan.getId(),
	                calisan.getName(),
	                calisan.getSurname(),
	                calisan.getMaas(),
	                calisan.getDepartment(),
	                calisan.getDate()
	        );
	

}
}
