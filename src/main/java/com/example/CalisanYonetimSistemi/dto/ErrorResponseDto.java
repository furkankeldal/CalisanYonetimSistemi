package com.example.CalisanYonetimSistemi.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorResponseDto {
    private String hata;
    private String mesaj;
    private LocalDateTime zaman;
}
