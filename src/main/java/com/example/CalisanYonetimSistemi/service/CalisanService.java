package com.example.CalisanYonetimSistemi.service;

import java.util.List;

import com.example.CalisanYonetimSistemi.dto.CalisanRequestDto;
import com.example.CalisanYonetimSistemi.dto.CalisanResponseDto;
import com.example.CalisanYonetimSistemi.dto.ToplamMaasDto;

public interface CalisanService {
	CalisanResponseDto createEmployee(CalisanRequestDto dto);
	CalisanResponseDto getByIdEmployee(Long id);
	List<CalisanResponseDto> getAllEmployees();
	List<CalisanResponseDto> getByDepartment(String department);
	CalisanResponseDto updateCalisan(Long id, CalisanRequestDto dto);
	CalisanResponseDto updateMaas(Long id, Long yeniMaas);
	CalisanResponseDto updateDepartment(Long id, String yeniDepartment);
	void deleteCalisan(Long id);
	ToplamMaasDto toplamMaas();
	List<CalisanResponseDto> getCalisanByName(String name);
}
