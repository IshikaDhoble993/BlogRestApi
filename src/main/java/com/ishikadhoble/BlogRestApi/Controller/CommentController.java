package com.ishikadhoble.BlogRestApi.Controller;

import com.ishikadhoble.BlogRestApi.entity.Comment;
import com.ishikadhoble.BlogRestApi.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("api/posts")
@RestController


public class CommentController {
@Autowired
    private CommentService commentService;

@PostMapping("/{postId}/comments")
    public ResponseEntity<Comment> createComment (@PathVariable ("postId") Long postId , @RequestBody Comment comment) {

    var data = commentService.creatComment(postId, comment);
    return new ResponseEntity<>(data , HttpStatus.CREATED);
}

@GetMapping("/{postId}/comments")
    public ResponseEntity<?> getCommentByPostId ( @PathVariable ("postId") Long postId){
    var data = commentService.getCommentByPost(postId);
    return new ResponseEntity<>(data , HttpStatus.OK);


}

@GetMapping("/{postId}/comments/{commentId}")
    public ResponseEntity<?> getCommentByCommentId ( @PathVariable ( "postId") Long postId , @PathVariable ("commentId") Long commentId) {
    var data = commentService.getCommentbyId(postId,commentId);
    return new ResponseEntity<>(data, HttpStatus.OK);
}

@PutMapping("/{postId}/comments/{commentId}")
public ResponseEntity<?> updateComment ( @PathVariable ( "postId") Long postId , @PathVariable ("commentId") Long commentId, Comment updateComment) {
    var data = commentService.updateCOmMeNt(postId,commentId,updateComment);
    return new ResponseEntity<>(data , HttpStatus.OK);
}

@DeleteMapping("/{postId}/comments/{commentId}")
public ResponseEntity<?> updateComment ( @PathVariable ( "postId") Long postId , @PathVariable ("commentId") Long commentId){
    commentService.deleteComment(postId, commentId);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
}


}
