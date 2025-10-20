package com.learning.blog.validator.impl;

import com.learning.blog.validator.ValidPassword;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PaswordValidator implements ConstraintValidator<ValidPassword, String> {
	
	    @Override
	    public boolean isValid(String value, ConstraintValidatorContext context) {
	        return value != null && value.matches("^(?=.*[A-Z])(?=.*\\d).+$");
	    }

}
