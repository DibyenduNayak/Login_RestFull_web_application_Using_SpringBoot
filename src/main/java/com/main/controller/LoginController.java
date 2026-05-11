package com.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.main.controller.request.LoginReq;
import com.main.controller.response.LoginResponse;
import com.main.service.LoginService;

@RestController
@RequestMapping("/user/api/")
public class LoginController {
	
	@Autowired
	LoginService loginService;
	
	@GetMapping("login")
	public ResponseEntity<LoginResponse> doLogin(@RequestBody LoginReq request) {
		 System.out.println( "User Name :" + request.getUser());
		 loginService.login(request.getUser(), request.getPassword());
		 LoginResponse lr = new LoginResponse();
		 lr.setMessage("login successfull");
		return ResponseEntity.ok(lr);
	}

}
