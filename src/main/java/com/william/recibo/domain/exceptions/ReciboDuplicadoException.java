package com.william.recibo.domain.exceptions;

public class ReciboDuplicadoException extends RuntimeException{
    public ReciboDuplicadoException(String message){
        super(message);
    }
}
