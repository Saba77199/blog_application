package com.learning.blog.services;

import java.util.List;

import com.learning.blog.dto.UserDto;

public interface UserService {
	
	UserDto resgisterUser(UserDto userDto);
	
	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user, Integer userId);
	UserDto getUserById(Integer userId);
	List<UserDto> getAllUser();
	void deleteUser(Integer userId);

}
