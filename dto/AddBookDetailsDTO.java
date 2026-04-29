package com.library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddBookDetailsDTO {
	
	private int id;
	@NotBlank(message="Invalid title")
	private String title;
	@NotBlank(message="Invalid author")
	private String author;
	@NotBlank(message="Invalid category")
	private String category;
	@NotBlank(message="Invalid language")
	private String language;
	private int noofpages;
	private int price;
	

}
