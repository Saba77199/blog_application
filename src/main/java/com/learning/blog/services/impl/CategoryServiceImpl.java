package com.learning.blog.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.blog.dto.CategoryDto;
import com.learning.blog.entities.Category;
import com.learning.blog.exceptions.ResourceNotFoundException;
import com.learning.blog.repositories.CategoryRepository;
import com.learning.blog.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	
	public CategoryDto createCategory(CategoryDto categoryDto) {
		Category category = modelMapper.map(categoryDto, Category.class);
		Category saveCategory = categoryRepository.save(category);
		return modelMapper.map(saveCategory, CategoryDto.class);
	}

	
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category with" , " id ", categoryId));
		Category updateCategory = modelMapper.map(categoryDto, Category.class);
		category.setCategoryTitle(updateCategory.getCategoryTitle());
		category.setCategoryDescription(updateCategory.getCategoryDescription());
		return modelMapper.map(categoryRepository.save(category), CategoryDto.class);
	}

	public void deleteCategory(Integer categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category " , " id ", categoryId));
		categoryRepository.delete(category);
	}

	public CategoryDto getCategory(Integer categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category " , " id ", categoryId));
		return modelMapper.map(category, CategoryDto.class);
	}

	public List<CategoryDto> getAllCategory() {
		List<Category> categoryList = categoryRepository.findAll();
		List<CategoryDto> categoryDtoList = categoryList.stream().map(category -> modelMapper.map(category, CategoryDto.class)).collect(Collectors.toList());
		return categoryDtoList;
	}

}
