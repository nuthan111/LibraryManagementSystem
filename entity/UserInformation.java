package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class UserInformation {
	    @Id
	    @GeneratedValue(strategy =GenerationType.IDENTITY )
		private int userid;
		private String firstname;
		private String lastname;
		private String emailid;
		private String password;
		private long mobilenumber;
		private String gender;
		private String address;
		

}