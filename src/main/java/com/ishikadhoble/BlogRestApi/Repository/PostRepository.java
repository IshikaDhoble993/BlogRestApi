package com.ishikadhoble.BlogRestApi.Repository;

import com.ishikadhoble.BlogRestApi.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
