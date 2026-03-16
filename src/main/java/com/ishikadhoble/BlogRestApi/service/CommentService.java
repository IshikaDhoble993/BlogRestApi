package com.ishikadhoble.BlogRestApi.service;

import com.ishikadhoble.BlogRestApi.entity.Comment;

import java.util.List;

public interface CommentService {
 Comment creatComment(Long PostId, Comment comment);
 List<Comment> getCommentByPost (Long PostId);
 Comment getCommentbyId (Long postid , Long commentid);
 Comment updateCOmMeNt (Long postId , Long commentId , Comment updatedComment);
 void deleteComment (Long postId , Long commentId);
}
