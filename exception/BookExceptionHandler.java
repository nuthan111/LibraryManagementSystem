package com.library.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.ui.Model;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class BookExceptionHandler {
	

		
		@ExceptionHandler(MethodArgumentNotValidException.class)
		public String bookInvalidExceptionHandler(MethodArgumentNotValidException ex,Model model)
		{
			Map<String,String> allfieldException=new HashMap<String,String>();
			
			List<ObjectError> allErrors=ex.getBindingResult().getAllErrors();
			
			allErrors.forEach(error ->{
				String field=((FieldError) error).getField();
				String msg=error.getDefaultMessage();
				allfieldException.put(field,msg);
			});
			model.addAttribute("allfielderrors",allfieldException);
			return "AddBookDetails";
			

	}

}
