package com.main.exception.loginexceptionhandler;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.main.exception.UserNotFoundException;

@RestControllerAdvice
public class LoginExceptionHandler {

	@ExceptionHandler(UserNotFoundException.class)
	public String handleNotFoundException(UserNotFoundException usernotfoundexception) {
		
		System.out.println("exception block ....");
		return usernotfoundexception.getMessage();
	}
}
