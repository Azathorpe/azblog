package com.azathorpe.blog.utils.encrypt;

import com.password4j.Password;

public class PasswordEncrypt {
    /**
     * 加密密码
     */
    public static String encrypt(String password) {
        return Password.hash(password)
                .addRandomSalt(12)
                .withArgon2()
                .getResult();
    }

    /**
     * 解密
     */
    public static boolean verify(String password, String storedHash) {
        if (password == null || storedHash == null || storedHash.isEmpty())
            return false;

        try {
            return Password.check(password, storedHash)
                    .withArgon2();
        } catch (Exception e) {
            //TODO: 换log
            System.out.println(e.getMessage());
            return false;
        }
    }
}
