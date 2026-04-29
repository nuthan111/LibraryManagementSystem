package com.library.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import com.library.dao.UserInformationDAO;
import com.library.dto.UserInformationDTO;
import com.library.entity.UserInformation;
@Service
public class UserService {
	
	@Autowired
	UserInformationDAO userinformationdao;
	
	@Autowired
	ModelMapper mapper;
	public boolean userRegistration(UserInformationDTO userinformationdto) {
		UserInformation userinformation=mapper.map(userinformationdto,UserInformation.class);
		
		UserInformation insertUserDetails=userinformationdao.insertUserInformation(userinformation);
		if(insertUserDetails!=null)
		{
			return true;
		}
		else
		{
			return false;
		}
		
	}

}
