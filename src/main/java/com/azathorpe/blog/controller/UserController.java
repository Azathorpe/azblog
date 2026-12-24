package com.azathorpe.blog.controller;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.entity.Users;
import com.azathorpe.blog.entity.Userss;
import com.azathorpe.blog.entity.dto.UserDTO;
import com.azathorpe.blog.entity.dto.UserLoginIn;
import com.azathorpe.blog.entity.vo.UserVO;
import com.azathorpe.blog.service.UserService;
import com.azathorpe.blog.utils.AzServlet;
import com.azathorpe.blog.utils.Result;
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
import java.util.ArrayList;
import java.util.List;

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
            Users users = new Users(userService.getAllUser());
            Userss tempuss = new Userss();
            ArrayList<Users> usersList = new ArrayList<>();
            usersList.add(users);
            usersList.add(users);
            usersList.add(users);
            usersList.add(users);

            tempuss.setUsers(usersList);
            out.print(tempuss.simpleView());
            out.close();
        }
    }


    @GET
    @RoutePath(path = "/getUserById")
    class GetUserById implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            String userid = req.getParameter("userid");

            System.out.println(userid);

            Result<User> userById = userService.getUserById(Integer.parseInt(userid));
            PrintWriter out = resp.getWriter();
            if (userById.isStatue()) {
                out.println(userById.getObj());
            } else {
                // TODO: impl here
                out.println("no");
            }
            out.close();
        }
    }

    @GET
    @RoutePath(path = "/getUserByName")
    class GetUserByName implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            String userid = req.getParameter("username");

            Result<List<User>> userById = userService.getUserByName(userid);
            PrintWriter out = resp.getWriter();
            if (userById.isStatue()) {
                userById.getObj().stream().map(UserVO::new).forEach(e -> out.println(e.simpleView()));
//                Users users = new Users(userById.getObj());
//                out.println(users.simpleView());
            } else {
                // TODO: impl here
                out.println("no");
            }
            out.close();
        }
    }

    @POST
    @RoutePath(path = "/register")
    class RegisterUser implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            // FIXUPME?  如果这里可以一键解析就好了 :(
            // 提交: 83f91cf2 尝试实现了这个部分
            UserDTO userDTO = new UserDTO();
            userDTO.getFromWeb(req);
            Result<UserVO> userVOResult = userService.registerUser(userDTO);

            PrintWriter out = resp.getWriter();
            if (userVOResult.isStatue()) {
                out.println(userVOResult.getObj().simpleView());
            } else
                out.println(userVOResult.getMsg());
            out.close();
        }
    }

    @POST
    @RoutePath(path = "/login")
    class LoginUser implements Route {
        @Override
        public void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            UserLoginIn userLoginIn = new UserLoginIn();
            userLoginIn.getFromWeb(req);

            Result<UserVO> login = userService.login(userLoginIn);

            PrintWriter out = resp.getWriter();

            if (login.isStatue()) {
                out.println(login.getObj().simpleView());
            } else {
                out.println(login.getMsg());
            }

            out.close();
        }
    }
}
