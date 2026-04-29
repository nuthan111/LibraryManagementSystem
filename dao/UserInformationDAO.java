package com.library.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.UserInformation;
import com.library.repository.UserRepository;

@Repository
public class UserInformationDAO {
	

	@Autowired
	UserRepository userrepository;
	
	
	public UserInformation insertUserInformation(UserInformation userinformation)
	{
		return userrepository.save(userinformation);
	}
}
