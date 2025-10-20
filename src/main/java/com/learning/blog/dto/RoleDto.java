package com.learning.blog.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class RoleDto {
	
	@Id
	private Integer id;
	
	private String name;

}
