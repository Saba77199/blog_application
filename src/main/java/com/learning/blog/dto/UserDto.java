package com.learning.blog.dto;

import java.util.HashSet;
import java.util.Set;

import com.learning.blog.entities.Role;
import com.learning.blog.validator.ValidPassword;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDto {
	private int id;
	
	@NotEmpty
	@Size(min = 3, message = "User name must be greater than or equal to 3 character")
	private String name;
	
	@Email(message = "Email address is not valid")
	private String email;
	
	@ValidPassword
	private String password;
	
	@NotEmpty
	private String about;
	
	private Set<RoleDto> roles = new HashSet<>();
}
