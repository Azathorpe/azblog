package com.azathorpe.blog.controller;

import com.azathorpe.blog.service.UserService;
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

@WebServlet("/api/user/*")
public class UserController extends AzServlet {

    UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // FIXME: replace logback
        System.out.println(req.getPathInfo());
        dispatch(req, resp, GET.class);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        dispatch(req, resp, POST.class);
    }

    @GET
    @RoutePath(path = "/getAll")
    class GetAllUser implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            PrintWriter out = resp.getWriter();
            userService.getAllUser().forEach(out::println);
            out.close();
        }
    }

}
