package com.hospital.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class UserController {
	 @GetMapping("/home")
	    public String userHome() {
	        return "user-home";
	    }

}
