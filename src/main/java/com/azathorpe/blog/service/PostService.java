package com.azathorpe.blog.service;

import com.azathorpe.blog.entity.Post;
import com.azathorpe.blog.entity.dto.PostDTO;
import com.azathorpe.blog.repository.PostRepository;
import com.azathorpe.blog.utils.Result;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public class PostService {
    PostRepository postRepository = new PostRepository();

    public Result<List<Post>> getAllPosts() {
        return Result.ok(postRepository.findAll());
    }

    public Result<List<Post>> getPostByAuthorId(int authorId) {
        return Result.ok(postRepository.getAllPostsByAuthorId(authorId));
    }

    public Result<Void> sendPost(HttpServletRequest req, PostDTO postDTO) {
        Post post = new Post(postDTO);
        int loginIdent = Integer.parseInt(req.getSession().getAttribute(UserService.LOGIN_USER_IDENT).toString());
        post.setAuthorId(loginIdent);

        if (postRepository.add(post))
            return Result.ok();
        return Result.fail();
    }
}
