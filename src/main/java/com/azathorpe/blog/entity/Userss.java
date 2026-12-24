package com.azathorpe.blog.entity;

import java.util.ArrayList;
import java.util.List;

@Deprecated
// 这个纯拿来玩的 别用嗷
public class Userss extends FastParse<Userss> {

    List<Users> users = new ArrayList<>();

    public Userss() {
        super(Userss.class);
    }

    public Userss(Class<Userss> entityClass, List<Users> users) {
        super(entityClass);
        this.users = users;
    }

    public List<Users> getUsers() {
        return users;
    }

    public void setUsers(List<Users> users) {
        this.users = users;
    }
}
