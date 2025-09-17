package com.parkin.Library.Management.Mini_System.exception;

public class BadRequestException extends ApiException {

    public BadRequestException(String msg){
        super(msg);
    }
}
