package com.learning.blog.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.learning.blog.config.AppConstants;
import com.learning.blog.dto.UserDto;
import com.learning.blog.entities.Role;
import com.learning.blog.entities.User;
import com.learning.blog.exceptions.ResourceNotFoundException;
import com.learning.blog.repositories.RoleRepository;
import com.learning.blog.repositories.UserRepository;
import com.learning.blog.services.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
    private PasswordEncoder passwordEncoder;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RoleRepository roleRepository;


	@Autowired
	private ModelMapper modelMapper;

	public UserDto createUser(UserDto userdto) {
		User user = modelMapper.map(userdto, User.class);
		User savedUser = userRepository.save(user);
		return modelMapper.map(savedUser, UserDto.class);
	}

	public UserDto updateUser(UserDto userdto, Integer userId) {
		User userDetails = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", " id ", userId));
		User saveUser = modelMapper.map(userdto, User.class);
		userDetails.setName(saveUser.getName());
		userDetails.setEmail(saveUser.getEmail());
		userDetails.setPassword(saveUser.getPassword());
		userDetails.setAbout(saveUser.getAbout());
		User user = userRepository.save(userDetails);
		return modelMapper.map(user, UserDto.class);
	}

	@Override
	public UserDto getUserById(Integer userId) {
		User userDetails = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User with ", " id ", userId));
		return modelMapper.map(userDetails, UserDto.class);
	}

	@Override
	public List<UserDto> getAllUser() {
		List<User> userLists = userRepository.findAll();
		List<UserDto> userDtoLists = userLists.stream().map(user-> modelMapper.map(user, UserDto.class)).collect(Collectors.toList());
		return userDtoLists;
	}

	@Override
	public void deleteUser(Integer userId) {
		User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User with ", " id ", userId));
		userRepository.delete(user);
	}

	@Override
	public UserDto resgisterUser(UserDto userDto) {
		
		User user = modelMapper.map(userDto, User.class);
		
//		encode the password
		user.setPassword(this.passwordEncoder.encode(user.getPassword()));
		
//		roles
		Role role = roleRepository.findById(AppConstants.NORMAL_USER_ID).get();
		user.getRoles().add(role);
		User newUser = userRepository.save(user);
		
		
		return modelMapper.map(newUser, UserDto.class);
	}

}
