package com.azathorpe.blog.entity;

import com.azathorpe.blog.utils.anno.Column;
import com.azathorpe.blog.utils.anno.Entity;
import com.azathorpe.blog.utils.anno.Id;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Timestamp;

@Entity(schema = "user")
public class User {
    @Id
    @Column(name = "userid")
    long userid;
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
    }

    public User(long userid, String username, String password, String email, String phone, int gender, Timestamp createTime, Timestamp lastLoginIn) {
        this.userid = userid;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.createTime = createTime;
        this.lastLoginIn = lastLoginIn;
    }

    public String simpleView() {
        return "userid=" + userid +
                ", username=" + username +
                ", password=" + password +
                ", email=" + email +
                ", phone=" + phone +
                ", gender=" + gender +
                ", createTime=" + createTime +
                ", lastLoginIn=" + lastLoginIn;
    }

    public static User getFromWeb(HttpServletRequest req) {
        // 使用前提:
        // req里面所有Par都是和字段名(or 设置了Column的名)相同
        User res = new User();
        try {
            Field[] declaredFields = User.class.getDeclaredFields();
            for (Field field : declaredFields) {
                String fieldName = field.getName();
                if (field.getAnnotation(Column.class) != null && !field.getAnnotation(Column.class).name().isEmpty())
                    fieldName = field.getAnnotation(Column.class).name();

                String col = req.getParameter(fieldName);
                if (col == null || col.isEmpty())
                    continue;
                String setterName =
                        "set" + Character.toUpperCase(field.getName().charAt(0)) + field.getName().substring(1);
                Method setterMethod = User.class.getMethod(setterName, field.getType());
                // FIXME: 可能会出问题 多review
                // 问题: 只做了int的适配, 有其他可能么?
                if (field.getType() == int.class)
                    setterMethod.invoke(res, Integer.parseInt(col));
                else
                    setterMethod.invoke(res, field.getType().cast(col));
            }
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        return res;
    }

    public long getUserid() {
        return userid;
    }

    public void setUserid(long userid) {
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
