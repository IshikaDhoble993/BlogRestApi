package com.ishikadhoble.BlogRestApi.Repository;

import com.ishikadhoble.BlogRestApi.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPostId(Long postId);
}
