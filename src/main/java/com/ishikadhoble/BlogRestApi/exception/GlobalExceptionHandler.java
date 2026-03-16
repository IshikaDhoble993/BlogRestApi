package com.ishikadhoble.BlogRestApi.exception;

import com.ishikadhoble.BlogRestApi.payload.ErrorDetail;
import jakarta.annotation.Nullable;
import lombok.Data;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice

public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler (ResourceNotFound.class)
    public ResponseEntity<ErrorDetail> handleResourceNotFoundException(ResourceNotFound ex , WebRequest request)
    {
        ErrorDetail errorDetail = new ErrorDetail (
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return ResponseEntity.status(404).body(errorDetail);
    }

    @ExceptionHandler (BlogApiException.class)
    public ResponseEntity<ErrorDetail> handleBlogApiException ( BlogApiException ex, WebRequest request){
        ErrorDetail errorDetail=new ErrorDetail( new Date() , ex.getMessage() , request.getDescription(false));
        return ResponseEntity.status(ex.getStatus()).body(errorDetail);
    }

    @Override
    protected  @Nullable ResponseEntity<Object> handleMethodArgumentNotValid (MethodArgumentNotValidException ex , HttpHeaders headers ,
                                                                              HttpStatusCode status , WebRequest request)
    {
        Map<String , String > errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors , HttpStatus.BAD_REQUEST);
    }




}
