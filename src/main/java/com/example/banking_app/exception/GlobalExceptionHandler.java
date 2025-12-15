package com.example.banking_app.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountException.class)
    public ResponseEntity<ErrorDetails>handleAccountExceptioEntity(AccountException  exception, WebRequest  webRequest){
     
    ErrorDetails errorDetails = new ErrorDetails(
        LocalDateTime.now(),
        exception.getMessage(),
        webRequest.getDescription(false),
        "ACCOUNT_NOT_FOUND"
        );
    return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
   }
   // Handle Generic exception 
   
   @ExceptionHandler(Exception.class)
   public ResponseEntity<ErrorDetails> handleGenericExceptioEntity(Exception exception, WebRequest webRequest){
      ErrorDetails errorDetails = new ErrorDetails(
        LocalDateTime.now(),
           exception.getMessage(),
           webRequest.getDescription(false),
           "INTERNAL_SERVER_ERROR"
      );
      return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
   }
}
