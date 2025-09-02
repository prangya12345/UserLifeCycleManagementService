package com.example.demo.user.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDTO {

	
	
	
	@NotBlank(message="first name can not be empty")
	private String firstName;
	
	@NotBlank(message="last name can not be empty")
	private String lastName;
	@Email
	private String emailAddress;

	
	
	}
