package com.example.CalisanYonetimSistemi.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Calisan")
public class Calisan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="name")
	@Size(min=2, max=50)
	@NotBlank
	private String name;
	
	@Column(name = "surname")
	@NotBlank
	private String surname;
	
	@Column(name="department")
	private String department;
	
	@Column(name="maas")
	@Min(0)
	private Long maas;
	
	@CreationTimestamp
	private LocalDateTime date;
	

}
