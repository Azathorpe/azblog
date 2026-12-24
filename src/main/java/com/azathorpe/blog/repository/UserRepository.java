package com.azathorpe.blog.repository;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.entity.dto.UserDTO;
import com.azathorpe.blog.utils.Repository;
import com.azathorpe.blog.utils.encrypt.PasswordEncrypt;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UserRepository extends Repository<User, Integer> {
    public UserRepository() {
        super(User.class);
    }

    public List<User> findUserByUsername(String username) {
        try {
            // TODO: 这里可以实现? 找字段? 匹配?
            return parseAll(executeQuery("SELECT * FROM " + getSchemaName() + " WHERE username = '" + username + "';"));
//            return Optional.ofNullable(instance(executeQuery("SELECT * FROM " + getSchemaName() + " WHERE username = ?", username)));
        } catch (SQLException | NoSuchMethodException | InvocationTargetException | InstantiationException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Integer> addUserGetId(User user) {
        String encrypt = PasswordEncrypt.encrypt(user.getPassword());
        user.setPassword(encrypt);
        return addWithIds(user);
    }
}
