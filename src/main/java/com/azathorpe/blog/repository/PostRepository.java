package com.azathorpe.blog.repository;

import com.azathorpe.blog.entity.Post;
import com.azathorpe.blog.utils.Repository;

public class PostRepository extends Repository<Post, Integer> {
    public PostRepository() {
        super(Post.class);
    }
}
