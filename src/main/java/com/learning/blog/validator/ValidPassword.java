package com.learning.blog.validator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.learning.blog.validator.impl.PaswordValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PaswordValidator.class)
public @interface ValidPassword {
	
	String message() default "Password must contains atleast 1 number and 1 upper case character.";

	Class<?>[] groups() default {};
	
	Class<? extends Payload>[] payload()  default {};

}

