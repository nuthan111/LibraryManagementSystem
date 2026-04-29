package com.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.AdminLogin;
import com.library.repository.AdminRepository;

@Repository
public class AdminLoginDAO {
	
	@Autowired
	AdminRepository adminrepository;
	
	public AdminLogin insertadmindetails(AdminLogin adminlogin)
	{
		return adminrepository.save(adminlogin);
	}

}
