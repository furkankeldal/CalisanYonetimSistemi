package com.example.CalisanYonetimSistemi.exception;

public class CalisanBulunamadiException extends RuntimeException {
	
	public CalisanBulunamadiException(String message) {
		super(message);
	}
	
	public CalisanBulunamadiException(String message, Throwable cause) {
		super(message,cause);
	}

}
