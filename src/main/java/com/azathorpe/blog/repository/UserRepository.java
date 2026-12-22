package com.azathorpe.blog.repository;

import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.utils.Repository;

public class UserRepository extends Repository<User, Integer> {
    public UserRepository() {
        super(User.class);
    }
}
