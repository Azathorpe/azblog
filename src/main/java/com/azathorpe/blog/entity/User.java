package com.azathorpe.blog.entity;

import com.azathorpe.blog.entity.dto.UserDTO;
import com.azathorpe.blog.utils.anno.Column;
import com.azathorpe.blog.utils.anno.Entity;
import com.azathorpe.blog.utils.anno.Id;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.time.Instant;

@Entity(schema = "user")
public class User extends FastParse<User> {
    @Id
    @Column(name = "userid")
    int userid;
    @Column
    String username;
    @Column
    String password;
    @Column
    String email;
    @Column
    String phone;
    @Column
    int gender;
    @Column
    Timestamp createTime;
    @Column
    Timestamp lastLoginIn;

    public User() {
        super(User.class);
        setCreateTime();
    }

    public User(int userid, String username, String password, String email, String phone, int gender, Timestamp createTime, Timestamp lastLoginIn) {
        super(User.class);
        this.userid = userid;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.createTime = createTime;
        this.lastLoginIn = lastLoginIn;
    }

    public User(UserDTO user) {
        super(User.class);
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.email = user.getEmail();
        this.phone = user.getPhone();
        this.gender = user.getGender();

        setCreateTime();
    }

    public void setCreateTime() {
        // create time
        this.createTime = Timestamp.from(Instant.now());
    }

//    public String simpleView() {
//        return "userid=" + userid +
//                ", username=" + username +
//                ", password=" + password +
//                ", email=" + email +
//                ", phone=" + phone +
//                ", gender=" + gender +
//                ", createTime=" + createTime +
//                ", lastLoginIn=" + lastLoginIn;
//    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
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
