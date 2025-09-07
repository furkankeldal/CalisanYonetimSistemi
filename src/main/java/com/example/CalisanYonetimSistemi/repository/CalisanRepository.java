package com.example.CalisanYonetimSistemi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.CalisanYonetimSistemi.model.Calisan;


public interface CalisanRepository extends JpaRepository<Calisan, Long> {
	List<Calisan> findByDepartment(String department);
	
	List<Calisan> findByNameContainingIgnoreCase(String name);
}
