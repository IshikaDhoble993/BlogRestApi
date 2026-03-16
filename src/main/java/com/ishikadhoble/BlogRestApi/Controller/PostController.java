package com.ishikadhoble.BlogRestApi.Controller;

import com.ishikadhoble.BlogRestApi.entity.Post;
import com.ishikadhoble.BlogRestApi.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/posts")

@RestController

public class PostController {
    @Autowired
    private PostService postService;

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts(){
        List<Post> posts = postService.getAllPost();
        return ResponseEntity.ok(posts);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id){
        Post post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    @PostMapping
    public ResponseEntity<Post> addPost( @Valid  @RequestBody Post post) {
        Post addedpost = postService.createPost(post);
        return new ResponseEntity<>(addedpost, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost( @PathVariable Long id ,
                            @RequestBody Post post) {

        Post updatedPost = postService.updatePost(id,post);
       return  ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost( @PathVariable Long id){
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
