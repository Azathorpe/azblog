package com.azathorpe.blog.service;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.entity.dto.UserDTO;
import com.azathorpe.blog.entity.dto.UserLoginIn;
import com.azathorpe.blog.entity.vo.UserVO;
import com.azathorpe.blog.repository.UserRepository;
import com.azathorpe.blog.utils.Result;
import com.azathorpe.blog.utils.encrypt.PasswordEncrypt;

import javax.servlet.http.HttpServletRequest;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public class UserService {

    public static final String LOGIN_USER_IDENT = "loginUserIdent";

    UserRepository userRepository = new UserRepository();

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public Result<User> getUserById(int id) {
        Optional<User> byId = userRepository.findById(id);
        return byId.map(Result::ok).orElseGet(() -> Result.fail("user not found"));
    }

    public Result<List<User>> getUserByName(String username) {
        List<User> userByUsername = userRepository.findUserByUsername(username);
        if (userByUsername.isEmpty())
            return Result.fail(userByUsername, "User not found");
        return Result.ok(userByUsername);
    }

    public Result<UserVO> registerUser(UserDTO user) {
        //TODO: impl
        List<Integer> integers = userRepository.addUserGetId(new User(user));
        if (integers.isEmpty())
            return Result.fail();
        Optional<User> byId = userRepository.findById(integers.get(0));
        return byId
                .map(value -> Result.ok(new UserVO(value)))
                .orElseGet(() -> Result.fail(null, "User Id not found, please contact admin, ErrorCode: US-RU"));
    }

    public Result<UserVO> login(UserLoginIn userLoginIn, HttpServletRequest req) {
        // Captcha...
        String realCaptcha = (String) req.getSession().getAttribute("captcha");
        if (userLoginIn.getCaptcha() == null || realCaptcha == null
                || !userLoginIn.getCaptcha().equalsIgnoreCase(realCaptcha)) {
            return Result.fail("验证码错误");
        }
        req.getSession().removeAttribute("captcha"); // 一次性使用

        // Login
        List<User> userByUsername = userRepository.findUserByUsername(userLoginIn.getUsername());
        if (userByUsername.isEmpty())
            return Result.fail(null, "User not found, please contact admin, ErrorCode: US-login");

        // 查找
        for (User u : userByUsername)
            if (PasswordEncrypt.verify(userLoginIn.getPassword(), u.getPassword())) {
                // 更新最后登录时间
                u.setLastLoginIn(Timestamp.from(Instant.now()));
                userRepository.update(u, u.getUserid());

                return Result.ok(new UserVO(u));
            }
        return Result.fail(null, "User not fount, please check username and password");
    }

    public void setLoginIdent(HttpServletRequest req, int userid) {
        req.getSession().setAttribute(LOGIN_USER_IDENT, userid);
    }

    public void logout(HttpServletRequest req) {
        req.getSession().invalidate();
    }
}
