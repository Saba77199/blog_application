package com.learning.blog.services.impl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.learning.blog.dto.PostDto;
import com.learning.blog.dto.PostResponse;
import com.learning.blog.entities.Category;
import com.learning.blog.entities.Post;
import com.learning.blog.entities.User;
import com.learning.blog.exceptions.ResourceNotFoundException;
import com.learning.blog.repositories.CategoryRepository;
import com.learning.blog.repositories.PostRepository;
import com.learning.blog.repositories.UserRepository;
import com.learning.blog.services.PostService;

@Service
public class PostServiceImpl implements PostService {

	@Autowired
	PostRepository postRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", " id ", userId));
		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", " id ", categoryId));

		Post post = postRepository.save(modelMapper.map(postDto, Post.class));
		post.setImageName("deafult.png");
		post.setCreatedDate(new Date());
		post.setCategory(category);
		post.setUser(user);
		return modelMapper.map(postRepository.save(post), PostDto.class);
	}

	@Override
	public PostDto updatePost(PostDto postDto, Integer postId) {
		Post updatedPost = postRepository.findById(postId)
				.orElseThrow(() -> new ResourceNotFoundException("Post", " id ", postId));
		updatedPost.setTitle(postDto.getTitle());
		updatedPost.setContent(postDto.getContent());
		updatedPost.setImageName(postDto.getImageName());
		return modelMapper.map(postRepository.save(updatedPost), PostDto.class);
	}

	@Override
	public void deletePost(Integer postId) {
		postRepository.delete(postRepository.findById(postId)
				.orElseThrow(() -> new ResourceNotFoundException("Post ", "id ", postId)));
	}

	@Override
	public PostResponse getAllPost(int pageSize, int pageNumber, String sortBy, String sortDir) {
		Sort sort = sortDir.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending()  ;
		Pageable pageble = PageRequest.of(pageNumber, pageSize, sort);
		Page<Post> pagePost = postRepository.findAll(pageble);
		List<Post> allPosts = pagePost.getContent();
		PostResponse postResponse = new PostResponse();
		List<PostDto> postList = allPosts.stream().map(post -> modelMapper.map(post, PostDto.class))
				.collect(Collectors.toList());
		postResponse.setContent(postList);
		postResponse.setPageSize(pagePost.getSize());
		postResponse.setPageNumber(pagePost.getNumber());
		postResponse.setTotalElements(pagePost.getTotalElements());
		postResponse.setTotalPages(pagePost.getTotalPages());
		postResponse.setLastPage(pagePost.isLast());
		return postResponse;
	}

	@Override
	public PostDto getPost(Integer postId) {
		Post post = postRepository.findById(postId)
				.orElseThrow(() -> new ResourceNotFoundException("Post", " id ", postId));
		return modelMapper.map(post, PostDto.class);
	}

	@Override
	public List<PostDto> getPostsByCategory(Integer categoryId) {
		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", " id ", categoryId));
		;
		List<Post> postList = postRepository.findByCategory(category);
		if (postList.isEmpty()) {
			throw new ResourceNotFoundException("Posts ", " category id ", categoryId);
		}
		return postList.stream().map(post -> modelMapper.map(post, PostDto.class)).collect(Collectors.toList());
	}

	@Override
	public List<PostDto> getPostsByUser(Integer userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", " id ", userId));
		List<Post> userPost = postRepository.findByUser(user);
		if (userPost.isEmpty()) {
			throw new ResourceNotFoundException("Posts ", " user id ", userId);
		}
		return userPost.stream().map(post -> modelMapper.map(post, PostDto.class)).collect(Collectors.toList());
	}

	@Override
	public List<PostDto> searchPosts(String keyword) {
		List<Post> byTitleContaining = postRepository.findByTitleContaining(keyword);
		return byTitleContaining.stream().map(post -> modelMapper.map(post, PostDto.class)).collect(Collectors.toList());
	}

}
