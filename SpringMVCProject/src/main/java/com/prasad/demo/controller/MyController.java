package com.prasad.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.prasad.demo.Exception.NoUserFound;
import com.prasad.demo.entity.LoginForm;


@Controller
public class MyController {
	@GetMapping("/hello")
	public String getFileName() {
		String name = "SpringMVC" ;
		return name ; 
	}
	
	@GetMapping("/getuser/{id}")
	public ResponseEntity<String>getuser(@PathVariable int id) throws NoUserFound{
		if(id==1) {
			return new ResponseEntity<>("Hello Prasad !!" , HttpStatus.OK) ; 
		}else {
			throw new NoUserFound("Incorrect Id .... Go & Have Coffee") ; 
		}
		
	}
	
	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("LoginForm" , new LoginForm()) ; 	
		return "login" ; 
		}
	
	@PostMapping("/login")
	public String login(Model model , @ModelAttribute("LoginForm") LoginForm loginForm) {
		if(loginForm.getUid().equals("Admin")&& loginForm.getPwd().equals("root")) {
			return "LoginSuccess" ; 
		}else {
			return "LoginFailure" ; 
		}
	}

}
