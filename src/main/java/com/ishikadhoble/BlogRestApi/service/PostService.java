package com.ishikadhoble.BlogRestApi.service;

import com.ishikadhoble.BlogRestApi.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> getAllPost();
    Post getPostById(Long id);
    Post createPost(Post post);
    Post updatePost(Long id, Post post);
    void deletePost(Long id);
}
