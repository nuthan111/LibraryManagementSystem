package com.library.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInformationDTO {
	private int userid;
	@NotBlank(message="Invalid first name")
	private String firstname;
	@NotBlank(message="Invalid last name")
	private String lastname;
	@Email(message="Invalid Emailid")
	private String emailid;
	private String password;
	@Max(value = 9999999999l,message="Invalid Mobile number")
	@Min(value = 6000000000l,message="Invalid Mobile number")
	private long mobilenumber;
	@NotBlank(message="Invalid gender name")
	private String gender;
	@NotBlank(message="Invalid address name")
	private String address;
	

}
