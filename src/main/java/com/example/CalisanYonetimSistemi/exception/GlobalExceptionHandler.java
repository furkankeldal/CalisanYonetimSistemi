package com.example.CalisanYonetimSistemi.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.CalisanYonetimSistemi.dto.ErrorResponseDto;

@ControllerAdvice
public class GlobalExceptionHandler {

    
    @ExceptionHandler(CalisanBulunamadiException.class)
    public ResponseEntity<ErrorResponseDto> handleCalisanNotFound(CalisanBulunamadiException ex) {
        String mesaj = ex.getMessage();
        if(ex.getCause() !=null) {
        	mesaj +=" | Sebep: " + ex.getCause().getMessage();
        }
    	
    	ErrorResponseDto error = new ErrorResponseDto(
                "Çalışan Bulunamadı",
                mesaj,
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    @ExceptionHandler(DepartmanBulunamadiException.class)
    public ResponseEntity<ErrorResponseDto> handleDepartmanNotFound(DepartmanBulunamadiException dex){
    	ErrorResponseDto error = new ErrorResponseDto(
    			"Departman Bulunamadı",
    			dex.getMessage(),
    			LocalDateTime.now());
    			
    			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidation(MethodArgumentNotValidException ex) {
        String mesaj = ex.getBindingResult().getFieldError().getDefaultMessage();
        ErrorResponseDto error = new ErrorResponseDto(
                "Validation Hatası",
                mesaj,
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGeneric(Exception ex) {
        ErrorResponseDto error = new ErrorResponseDto(
                "Hata",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}