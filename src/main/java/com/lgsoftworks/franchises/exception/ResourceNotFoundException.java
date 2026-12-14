package com.lgsoftworks.franchises.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resourceName,Long resourceId) {
        super(String.format("No se encontró %s con id %d", resourceName, resourceId));
    }
}
