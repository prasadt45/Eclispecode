package com.prasad.demo.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GenericExceptionHandler{
	@ExceptionHandler(NoUserFound.class)
	public ResponseEntity<String> NoUserFoundHandler(NoUserFound ex){
		String msg = ex.getMessage() ; 
		return new ResponseEntity<>(msg , HttpStatus.BAD_REQUEST) ; 
	}
}
