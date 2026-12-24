package com.azathorpe.blog.controller;

import com.azathorpe.blog.service.PostService;
import com.azathorpe.blog.utils.AzServlet;
import com.azathorpe.blog.utils.Route;
import com.azathorpe.blog.utils.anno.RoutePath;
import com.azathorpe.blog.utils.anno.web.GET;
import com.azathorpe.blog.utils.anno.web.POST;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/post/*")
public class PostController extends AzServlet {

    PostService postService = new PostService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        dispatch(req, resp, GET.class);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        dispatch(req, resp, POST.class);
    }

    @GET
    @RoutePath(path = "/getPosts")
    class GetPosts implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            PrintWriter out = resp.getWriter();

            List<com.azathorpe.blog.entity.Post> allPosts = postService.getAllPosts();
            for (com.azathorpe.blog.entity.Post p : allPosts)
                out.println(p.simpleView());

            out.close();
        }
    }

    @GET
    @RoutePath(path = "/getPostByAuthorId")
    class GetPostById implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            PrintWriter out = resp.getWriter();

            postService.getPostByAuthorId(Integer.parseInt(req.getParameter("authorId")))
                    .forEach(post -> out.println(post.simpleView()));

            out.close();
        }
    }

    @POST
    @RoutePath(path = "/post")
    class Post implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        }
    }
}
