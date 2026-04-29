package com.library.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.dao.BookDetailsDAO;
import com.library.dto.AddBookDetailsDTO;
import com.library.entity.AddBookDetails;

@Service
public class BookService {
	
	@Autowired
	BookDetailsDAO bookdetailsdao;
	
	@Autowired
	ModelMapper mapper;
	
	public boolean BookDetails(AddBookDetailsDTO bookdetailsdto)
	{
		AddBookDetails bookdetails=mapper.map(bookdetailsdto, AddBookDetails.class);
		AddBookDetails b=bookdetailsdao.insertBookDetails(bookdetails);
		if(b!=null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public List<AddBookDetails> getAllBookDetails(){
		return bookdetailsdao.findAllBookDetails();
	}
	
	

}
