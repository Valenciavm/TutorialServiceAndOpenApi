package com.eafit.tutorial.exception;

import java.util.Map;

public class ValidationException extends RuntimeException {
    private Map<String, String> errors;

    public ValidationException(String message){
        super(message);
    }

    public ValidationException(String message, Map<String, String> erros){
        super(message);
        this.errors = erros;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
    
}
