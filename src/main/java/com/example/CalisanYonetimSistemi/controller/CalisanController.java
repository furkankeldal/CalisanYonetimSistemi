package com.example.CalisanYonetimSistemi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CalisanYonetimSistemi.dto.CalisanRequestDto;
import com.example.CalisanYonetimSistemi.dto.CalisanResponseDto;
import com.example.CalisanYonetimSistemi.dto.ToplamMaasDto;
import com.example.CalisanYonetimSistemi.service.CalisanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/calisanlar")
public class CalisanController {
	
	@Autowired
	private CalisanService calisanService;
	
	@PostMapping
	public CalisanResponseDto create(@Valid @RequestBody CalisanRequestDto dto ) {
		return calisanService.createEmployee(dto);
	}
	@GetMapping
	public List<CalisanResponseDto> getAll(){
		return calisanService.getAllEmployees();
	}
	@GetMapping("/name")
	public List<CalisanResponseDto> getCalisanByName(@RequestParam String name){
		return calisanService.getCalisanByName(name);
	}
	
	@GetMapping("/{id}")
	public CalisanResponseDto getById(@PathVariable Long id ) {
		return calisanService.getByIdEmployee(id);
	}
	@PutMapping("/{id}")
	public CalisanResponseDto update(@PathVariable Long id,@RequestBody CalisanRequestDto dto) {
		return calisanService.updateCalisan(id, dto);
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		calisanService.deleteCalisan(id);
	}
	@GetMapping("/toplam-maas")
	public ToplamMaasDto toplamMaas() {
		return calisanService.toplamMaas();
	}
	@GetMapping("/department/{departmentName}")
	public List<CalisanResponseDto> getByDepartment(@PathVariable String departmentName) {
		return calisanService.getByDepartment(departmentName);
	}
	@PatchMapping("/{id}/maas")
	public CalisanResponseDto update(@PathVariable Long id,@RequestBody Long yeniMaas ) {
		return calisanService.updateMaas(id, yeniMaas);	
	}
	@PatchMapping("/{id}/department")
	public CalisanResponseDto update(@PathVariable Long id,@RequestBody String newDepartment) {
		return calisanService.updateDepartment(id, newDepartment.trim());
	}
	
	
	
	

}
