package com.aub.campusconnect.exception;

public class UnauthorizedException extends RuntimeException {
    
	private static final long serialVersionUID = 1L;//added by eclipse

	public UnauthorizedException(String message) {
        super(message);
    }
}