package com.ishikadhoble.BlogRestApi.service.Impl;

import com.ishikadhoble.BlogRestApi.Repository.CommentRepository;
import com.ishikadhoble.BlogRestApi.Repository.PostRepository;
import com.ishikadhoble.BlogRestApi.entity.Comment;
import com.ishikadhoble.BlogRestApi.entity.Post;
import com.ishikadhoble.BlogRestApi.exception.ResourceNotFound;
import com.ishikadhoble.BlogRestApi.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
   private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public Comment creatComment(Long PostId, Comment comment) {
        Post post = postRepository.findById(PostId).orElseThrow(()-> new ResourceNotFound("Post","postId",PostId)) ;
        //set post to comment
        comment.setPost(post);
        //save comment to db
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentByPost(Long PostId) {
        return commentRepository.findByPostId(PostId);
    }

    @Override
    public Comment getCommentbyId(Long postid, Long commentid) {
        Post post = postRepository.findById(postid).orElseThrow(()-> new ResourceNotFound("Post", "postId", postid)) ;
        Comment comment = commentRepository.findById(commentid).orElseThrow(()-> new ResourceNotFound("Comment", "commentId", commentid)) ;
        if(!comment.getPost().getId().equals(post.getId())){throw new RuntimeException("Comment does not belong to the post");}
        return comment;
    }

    @Override
    public Comment updateCOmMeNt(Long postId, Long commentId, Comment updatedComment) {

        Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFound("Post", "postId", postId)) ;
        Comment comment = commentRepository.findById(commentId).orElseThrow(()-> new RuntimeException("comment not found")) ;
        if( !comment.getPost().getId().equals(post.getId())){throw new ResourceNotFound("Comment", "commentId", commentId);}
        if(!comment.getPost().getId().equals(post.getId())){throw new RuntimeException("Comment does not belong to the post");}
        comment.setName(updatedComment.getName());
        comment.setEmail(updatedComment.getEmail());
        comment.setBody(updatedComment.getBody());
        return commentRepository.save(comment);
    }


    @Override
    public void deleteComment(Long postId, Long commentId) {

        Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFound("Post", "postId", postId)) ;
        Comment comment = commentRepository.findById(commentId).orElseThrow(()-> new RuntimeException("comment not found")) ;
        if( !comment.getPost().getId().equals(post.getId())) {throw new ResourceNotFound("Comment", "commentId", commentId);}
        if(!comment.getPost().getId().equals(post.getId())){throw new RuntimeException("Comment does not belong to the post");}

        commentRepository.delete(comment);

    }
}
