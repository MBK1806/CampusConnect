package com.aub.campusconnect.exception;

public class ResourceNotFoundException extends RuntimeException {
    
	private static final long serialVersionUID = 1L;//added by eclipse or else it'll give an error

	public ResourceNotFoundException(String message) {
        super(message);
    }
}
