package com.learning.blog.services;

import com.learning.blog.dto.CommentDto;

public interface CommentService {
	
//	create
	CommentDto createComment(CommentDto commentDto, Integer postId);
	
	void deleteComment(Integer commentId);

}
