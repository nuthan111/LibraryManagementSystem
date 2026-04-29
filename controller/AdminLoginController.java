package com.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminLoginController {
	
	
	@RequestMapping("/adminlogin")
	public String adminLogin()
	{
		return "AdminLogin";
	}
	
//	@RequestMapping("/adminloginpage");
//	public void adminLoginPage()

}
