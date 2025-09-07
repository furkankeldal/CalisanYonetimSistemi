package com.example.CalisanYonetimSistemi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalisanRequestDto {


    @Size(min = 2, max = 50)
    @NotBlank
    private String name;

    @NotBlank
    private String surname;

    private String department;

    @Min(0)
    private Long maas;
}
