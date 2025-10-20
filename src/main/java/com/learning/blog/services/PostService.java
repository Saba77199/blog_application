package com.learning.blog.services;

import java.util.List;

import com.learning.blog.dto.PostDto;
import com.learning.blog.dto.PostResponse;

public interface PostService {
	
//	create
	PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);
	
//	update
	PostDto updatePost(PostDto postDto, Integer postId);
	
//	delete
	void deletePost(Integer postId);
	
//	getAllPost
	PostResponse getAllPost(int pageSize, int pageNumber, String sortBy, String sortDir);
	
//	get Single post
	PostDto getPost(Integer postId);
	
//	get all posts by category
	List<PostDto> getPostsByCategory(Integer categoryId);
	
//	get All posts by user
	List<PostDto> getPostsByUser(Integer userId);
	
//	search post
	List<PostDto> searchPosts(String keyword);


}
