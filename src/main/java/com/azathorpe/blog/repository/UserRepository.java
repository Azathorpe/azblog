package com.azathorpe.blog.repository;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.utils.Repository;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.Optional;

public class UserRepository extends Repository<User, Integer> {
    public UserRepository() {
        super(User.class);
    }

    public Optional<User> findUserByUsername(String username) {
        try {
            // FIXME: 这里可以实现? 找字段? 匹配?
            return Optional.ofNullable(instance(executeQuery("SELECT * FROM " + getSchemaName() + " WHERE username = ?", username)));
        } catch (SQLException | NoSuchMethodException | InvocationTargetException | InstantiationException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
