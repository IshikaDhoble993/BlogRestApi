package com.ishikadhoble.BlogRestApi.exception;

import org.springframework.http.HttpStatus;

public class BlogApiException extends  RuntimeException {

    private HttpStatus status;
    private String message;

    public BlogApiException(HttpStatus status, String message){
        super(message);
        this.message=message;
        this.status=status;
    }

    public BlogApiException (String customMessage, HttpStatus status , String message){
        super(customMessage);
        this.status=status;
                this.message=message;
    }

    public  void setStatus(HttpStatus status) {
        this.status=status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message=message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
