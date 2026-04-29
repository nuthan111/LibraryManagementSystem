package com.library.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.AddBookDetails;
import com.library.entity.UserInformation;
import com.library.repository.BookRepository;

@Repository
public class BookDetailsDAO {
	
	@Autowired
	BookRepository bookrepository;
	
	public AddBookDetails insertBookDetails(AddBookDetails addbookdetails)
	{
		return bookrepository.save(addbookdetails);
		
	}
	
	
	public List<AddBookDetails> findAllBookDetails()
	{
		return bookrepository.findAll();
	}

}
