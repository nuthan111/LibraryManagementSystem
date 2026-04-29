package com.library.controller;
import com.library.exception.UserExceptionHandler;
import com.library.repository.UserRepository;
import com.library.service.BookService;
import com.library.service.UserService;

import jakarta.validation.Valid;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.library.LibraryManagementSystemApplication;
import com.library.dto.AddBookDetailsDTO;
import com.library.dto.UserInformationDTO;
import com.library.entity.AddBookDetails;


@Controller
@RequestMapping("/user")
public class UserController {

    private final ModelMapper beanOfModelMapper;

    private final UserExceptionHandler userExceptionHandler;
 
    private final LibraryManagementSystemApplication libraryManagementSystemApplication;

    private final UserRepository userRepository;

    UserController(UserRepository userRepository, LibraryManagementSystemApplication libraryManagementSystemApplication, UserExceptionHandler userExceptionHandler, ModelMapper beanOfModelMapper) {
        this.userRepository = userRepository;
        this.libraryManagementSystemApplication = libraryManagementSystemApplication;
        this.userExceptionHandler = userExceptionHandler;
        this.beanOfModelMapper = beanOfModelMapper;
    }
    @Autowired
	UserService userservice;
    
    @Autowired
    BookService bookservice;
    
	@RequestMapping("/userregistrationpage")
	public String userRegistration()
	{
		return "UserRegistration";
	}
	
	@RequestMapping("/registration")
	public void userRegistration(@Valid UserInformationDTO userinformationdto)
	{
		//System.out.println(userinformationdto);
		if(userservice.userRegistration(userinformationdto))
		{
			System.out.println("Sucessfully");
		}
		else
		{
			System.out.println("Not Sucessfull");
		}
		
	}
	
	@RequestMapping("bookdetailspage")
	public String bookDetails()
	{
		return "AddBookDetails";
	}
	
	@RequestMapping("/bookdetails")
	public String addBookDetails(@Valid AddBookDetailsDTO addbookdetailsdto,Model model)
	{
		if(bookservice.BookDetails(addbookdetailsdto))
		{
			List<AddBookDetails> allBookDetails=bookservice.getAllBookDetails();
			model.addAttribute("allbookdetails",allBookDetails);
			return "AllBookDetails";
		}
		else
		{
			return "Not Inserted";
		}
		}
}

