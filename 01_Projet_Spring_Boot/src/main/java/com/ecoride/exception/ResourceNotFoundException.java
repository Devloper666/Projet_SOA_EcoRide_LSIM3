package com.ecoride.exception;

/**
 * Exception levée lorsqu'une ressource demandée n'existe pas en mémoire.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
