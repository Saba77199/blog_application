package com.learning.blog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.blog.dto.JwtAuthRequest;
import com.learning.blog.dto.JwtAuthResponse;
import com.learning.blog.dto.UserDto;
import com.learning.blog.exceptions.ApiException;
import com.learning.blog.security.JWTTokenHelper;
import com.learning.blog.services.UserService;

@RestController
@RequestMapping("/api/v1/auth/")
public class AuthController {

	@Autowired
	private JWTTokenHelper jwtTokenHelper;

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private UserDetailsService userDetailService;
	
	@Autowired
	private UserService userService;

	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> createToken(@RequestBody JwtAuthRequest authRequest) throws Exception {

		authenticate(authRequest.getEmail(), authRequest.getPassword());

		UserDetails userDetails = userDetailService.loadUserByUsername(authRequest.getEmail());
		String token = jwtTokenHelper.generateToken(userDetails.getUsername());
		JwtAuthResponse response = new JwtAuthResponse();
		response.setToken(token);
		return new ResponseEntity<JwtAuthResponse>(response, HttpStatus.OK);
	}

	private void authenticate(String email, String password) throws Exception {
		UsernamePasswordAuthenticationToken userPasswordAuthToken = new UsernamePasswordAuthenticationToken(email,
				password);
		try {
			authManager.authenticate(userPasswordAuthToken);
		} catch (BadCredentialsException e) {
			System.out.println("Invalid details");
			throw new ApiException("Invalid username and password");
		}
	}
	
	
//	register new user API
	@PostMapping("/register")
	public ResponseEntity<UserDto> resgisterUser(@RequestBody UserDto userDto){
		UserDto resgisterUser = userService.resgisterUser(userDto);
		return new ResponseEntity<UserDto>(resgisterUser, HttpStatus.CREATED);
	}

}
