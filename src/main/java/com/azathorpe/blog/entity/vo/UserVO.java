package com.azathorpe.blog.entity.vo;

import com.azathorpe.blog.entity.FastParse;
import com.azathorpe.blog.entity.User;
import com.azathorpe.blog.utils.anno.Column;
import com.azathorpe.blog.utils.anno.Id;

import java.sql.Timestamp;

public class UserVO extends FastParse<UserVO> {
    int userId;
    String username;
    String email;
    String phone;
    int gender;
    Timestamp createTime;
    Timestamp lastLoginIn;

    public UserVO() {
        super(UserVO.class);
    }

    public UserVO(int userId, String username, String email, String phone, int gender, Timestamp createTime, Timestamp lastLoginIn) {
        super(UserVO.class);
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.createTime = createTime;
        this.lastLoginIn = lastLoginIn;
    }

    public UserVO(User user) {
        super(UserVO.class);
        this.userId = user.getUserid();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.phone = user.getPhone();
        this.gender = user.getGender();
        this.createTime = user.getCreateTime();
        this.lastLoginIn = user.getLastLoginIn();
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getGender() {
        return gender;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Timestamp getLastLoginIn() {
        return lastLoginIn;
    }

    public void setLastLoginIn(Timestamp lastLoginIn) {
        this.lastLoginIn = lastLoginIn;
    }
}
