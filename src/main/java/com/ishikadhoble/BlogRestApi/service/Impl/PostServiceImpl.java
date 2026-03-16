package com.ishikadhoble.BlogRestApi.service.Impl;

import com.ishikadhoble.BlogRestApi.Repository.PostRepository;
import com.ishikadhoble.BlogRestApi.entity.Post;
import com.ishikadhoble.BlogRestApi.exception.ResourceNotFound;
import com.ishikadhoble.BlogRestApi.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getAllPost() {
        return postRepository.findAll();
    }

    @Override
    public Post getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Post", "postId",id));
        return post;
    }

    @Override
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    @Override
    public Post updatePost(Long id, Post postUpdate) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Post", "postId", id));
        post.setTitle(postUpdate.getTitle());
        post.setDescription((String) postUpdate.getDescription());
        post.setContent(postUpdate.getContent());

        return postRepository.save(post);
    }

    @Override
    public void deletePost(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Post", "postId", id));
        postRepository.delete(post);

    }
}
