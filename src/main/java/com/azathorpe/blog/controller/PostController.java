package com.azathorpe.blog.controller;

import com.azathorpe.blog.entity.dto.PostDTO;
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
            writeJson(resp, postService.getAllPosts());
        }
    }

    @GET
    @RoutePath(path = "/getPostByAuthorId")
    class GetPostById implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            writeJson(resp, postService.getPostByAuthorId(Integer.parseInt(req.getParameter("authorId"))));
        }
    }

    @POST
    @RoutePath(path = "/sendpost")
    class SendPost implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            PostDTO postDTO = new PostDTO();
            postDTO.getFromWeb(req);
            writeJson(resp, postService.sendPost(req, postDTO));
        }
    }
}
