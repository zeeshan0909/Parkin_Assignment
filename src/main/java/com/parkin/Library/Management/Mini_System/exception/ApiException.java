package com.parkin.Library.Management.Mini_System.exception;


import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ApiException extends  RuntimeException {
    public ApiException(String msg){
        super(msg);
    }
}
