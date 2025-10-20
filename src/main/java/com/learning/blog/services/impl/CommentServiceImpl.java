package com.learning.blog.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.blog.dto.CommentDto;
import com.learning.blog.entities.Comment;
import com.learning.blog.entities.Post;
import com.learning.blog.exceptions.ResourceNotFoundException;
import com.learning.blog.repositories.CommentRepository;
import com.learning.blog.repositories.PostRepository;
import com.learning.blog.services.CommentService;

@Service
public class CommentServiceImpl implements CommentService {

	@Autowired
	private CommentRepository commentRepository;
	
	@Autowired
	private PostRepository postRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public CommentDto createComment(CommentDto commentDto, Integer postId) {
		Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post", " id ", postId));
		Comment comment = modelMapper.map(commentDto, Comment.class);
		comment.setPost(post);
		return modelMapper.map(commentRepository.save(comment), CommentDto.class);
		
	}

	@Override
	public void deleteComment(Integer commentId) {
		Comment comment = commentRepository.findById(commentId).orElseThrow(() -> new ResourceNotFoundException("Comment", " id ", commentId));
		commentRepository.delete(comment);
	}

}
