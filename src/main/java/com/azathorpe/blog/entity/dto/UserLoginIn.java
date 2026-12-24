package com.azathorpe.blog.entity.dto;

import com.azathorpe.blog.entity.FastParse;

public class UserLoginIn extends FastParse<UserLoginIn> {
    String username;
    String password;
    String captcha;

    public UserLoginIn() {
        super(UserLoginIn.class);
    }

    public UserLoginIn(String username, String password, String captcha) {
        super(UserLoginIn.class);
        this.username = username;
        this.password = password;
        this.captcha = captcha;
    }

    public String getCaptcha() {
        return captcha;
    }

    public void setCaptcha(String captcha) {
        this.captcha = captcha;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
