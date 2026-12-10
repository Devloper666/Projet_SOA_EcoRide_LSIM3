package com.ecoride.exception;

/**
 * Exception levée lorsqu'une règle métier est violée (ex: immatriculation déjà existante).
 */
public class BusinessException extends RuntimeException {

    private final String code;

    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
