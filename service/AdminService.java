package com.library.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.AdminLoginDAO;
import com.library.dto.AdminLoginDTO;
import com.library.entity.AdminLogin;


@Service
public class AdminService {
	
	@Autowired
	AdminLoginDAO adminlogindao;
	
	@Autowired
	ModelMapper mapper;
	
	
	public  boolean insertadmindetails(AdminLoginDTO adminlogindto)
	{
		AdminLogin adminlogin=mapper.map(adminlogindto, AdminLogin.class);
		AdminLogin admindetails=adminlogindao.insertadmindetails(adminlogin);
		
		if(admindetails!=null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

}
