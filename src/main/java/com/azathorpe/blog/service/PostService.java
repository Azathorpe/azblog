package com.azathorpe.blog.service;

import com.azathorpe.blog.entity.Post;
import com.azathorpe.blog.repository.PostRepository;

import java.util.List;

public class PostService {
    PostRepository postRepository = new PostRepository();

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public List<Post> getPostByAuthorId(int authorId) {
        return postRepository.getAllPostsByAuthorId(authorId);
    }
}
