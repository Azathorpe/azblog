package com.azathorpe.blog.service;

import com.azathorpe.blog.entity.Post;
import com.azathorpe.blog.repository.PostRepository;
import com.azathorpe.blog.utils.Result;

import java.util.List;

public class PostService {
    PostRepository postRepository = new PostRepository();

    public Result<List<Post>> getAllPosts() {
        return Result.ok(postRepository.findAll());
    }

    public Result<List<Post>> getPostByAuthorId(int authorId) {
        return Result.ok(postRepository.getAllPostsByAuthorId(authorId));
    }

    public Result<Void> sendPost(){

    }
}
