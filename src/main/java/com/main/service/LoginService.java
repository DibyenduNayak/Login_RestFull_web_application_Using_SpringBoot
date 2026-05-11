package com.main.service;

import org.springframework.stereotype.Service;

import com.main.exception.UserNotFoundException;

@Service
public class LoginService {

	public boolean login(String user, String password) {
		boolean isExit = checkUserWithDb(user, password);
		if (!isExit) {
			throw new UserNotFoundException("user" + user + "not found");
		}

		return isExit;
	}

	private boolean checkUserWithDb(String user, String password) {
		return true;
	}
}
