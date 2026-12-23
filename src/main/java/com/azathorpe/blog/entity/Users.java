package com.azathorpe.blog.entity;

import java.util.ArrayList;
import java.util.List;

public class Users extends FastParse<Users> {

    List<User> users = new ArrayList<>();

    public Users() {
        super(Users.class);
    }

    public Users(List<User> users) {
        super(Users.class);
        this.users = users;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
