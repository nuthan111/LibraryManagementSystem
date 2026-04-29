package com.library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AdminLoginDTO {
	@NotBlank(message="Invalid Emailid")
	private String emailid;
	@NotBlank(message="Invalid Password")
	private String password;

}
