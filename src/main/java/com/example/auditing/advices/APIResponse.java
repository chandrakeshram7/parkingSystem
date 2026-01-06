package com.example.auditing.advices;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
public class APIResponse<T> {
    private T data;

    private APIError apiError;

    private LocalDateTime timestamp;

    public APIResponse(){
        timestamp = LocalDateTime.now();
    }

    public APIResponse(T data){
        this();
        this.data = data;
    }

    public APIResponse(APIError apiError){
        this();
        this.apiError = apiError;
    }

}
