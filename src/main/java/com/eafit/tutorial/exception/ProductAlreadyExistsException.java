package com.eafit.tutorial.exception;


public class ProductAlreadyExistsException extends RuntimeException {
    
    public ProductAlreadyExistsException(String message){
        super(message);
    }

    public ProductAlreadyExistsException(String message, Throwable cause){
        super(message, cause);
    }

    /*public ProductAlreadyExistsException(String productName){
        super("Ya existe un producto con el nombre: " + productName);
    }*/

    //pagina 71
}
