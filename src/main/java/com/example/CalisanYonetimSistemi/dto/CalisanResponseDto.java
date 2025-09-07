package com.example.CalisanYonetimSistemi.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CalisanResponseDto {
	
	private Long id;
	
	private String name;
	
	private String username;
	
	private Long maas;
	
	private String department;
	
	private LocalDateTime date;

}
