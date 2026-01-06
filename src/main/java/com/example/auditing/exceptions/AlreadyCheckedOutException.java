package com.example.auditing.exceptions;


public class AlreadyCheckedOutException extends  RuntimeException{
    public AlreadyCheckedOutException(String message){
        super(message);
    }
}
