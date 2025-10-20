package com.learning.blog.services;

import java.util.List;

import com.learning.blog.dto.CategoryDto;

public interface CategoryService {
	
//	create
	CategoryDto createCategory(CategoryDto categoryDto);
	
//	update
	CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId);
	
//	delete
	void deleteCategory(Integer categoryId);
	
//	get
	CategoryDto getCategory(Integer categoryId);

//	getAll
	List<CategoryDto> getAllCategory();
}
