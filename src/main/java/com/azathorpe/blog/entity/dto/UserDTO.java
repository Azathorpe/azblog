package com.azathorpe.blog.entity.dto;

import com.azathorpe.blog.entity.FastParse;
import com.azathorpe.blog.utils.anno.Column;

public class UserDTO extends FastParse<UserDTO> {
    String username;
    String password;
    String email;
    String phone;
    int gender;

    public UserDTO() {
        super(UserDTO.class);
    }

    public UserDTO(String username, String password, String email, String phone, int gender) {
        super(UserDTO.class);
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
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
}
