package com.azathorpe.blog.service;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.entity.dto.UserDTO;
import com.azathorpe.blog.entity.vo.UserVO;
import com.azathorpe.blog.repository.UserRepository;
import com.azathorpe.blog.utils.Result;

import java.util.List;
import java.util.Optional;

public class UserService {

    UserRepository userRepository = new UserRepository();

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public Result<User> getUserById(int id) {
        Optional<User> byId = userRepository.findById(id);
        return byId.map(Result::ok).orElseGet(Result::fail);
    }

    public Result<User> getUserByName(String username) {
        Optional<User> userByUsername = userRepository.findUserByUsername(username);
        return userByUsername.map(Result::ok).orElseGet(Result::fail);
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

    public Result<UserVO> login(UserLoginIn userLoginIn) {
        List<User> userByUsername = userRepository.findUserByUsername(userLoginIn.getUsername());
        if (userByUsername.isEmpty())
            return Result.fail(null, "User not found, please contact admin, ErrorCode: US-login");

        // 查找
        for (User u : userByUsername)
            if (PasswordEncrypt.decrypt(userLoginIn.getPassword(), u.getPassword()))
                return Result.ok(new UserVO(u));
        return Result.fail(null, "User not fount, please check username and password");
    }
}
