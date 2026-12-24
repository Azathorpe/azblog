package com.azathorpe.blog.service;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

public class CaptchaService {
    String text = "1234567890qwertyuiopasdfghjklzxcvbnm";
    int codeLen = 6;
    Font codeFont = new Font("SANS_SERIF", Font.BOLD, 64);
    Random rand = new Random();
    int noiseCnt = rand.nextInt() % 10 + codeFont.getSize() / 8;

    public void genCaptcha(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("image/png");
        resp.setHeader("Cache-Control", "no-cache");

        // 使用前端发过来的时间戳 作为随机种子
        // FIXME: 可能有BUG 注意bro
        try {
            if (req.getParameter("t") != null)
                rand.setSeed(Long.parseLong(req.getParameter("t")));
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        int width = codeLen * codeFont.getSize(), height = codeFont.getSize() * 2;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = (Graphics2D) image.getGraphics();

        String curCode = genCode(codeLen);

        try {
            g2d.setFont(codeFont);

            int offset = 0;
            for (char c : curCode.toCharArray()) {
                // 上下偏移
                int UDoff = rand.nextInt(codeFont.getSize() / 2) - codeFont.getSize() / 3;
                // 颜色
                Color randomColor = new Color(rand.nextInt(255), rand.nextInt(255), rand.nextInt(255));
                g2d.setColor(randomColor);
                // 旋转
                AffineTransform old = g2d.getTransform();
                g2d.rotate(Math.toRadians(rand.nextInt(10)));
                g2d.drawString(String.valueOf(c), offset * codeFont.getSize(), codeFont.getSize() + UDoff);
                offset++;

                // 噪声
                for (int i = 0; i < noiseCnt; i++) {
                    g2d.fillRect(rand.nextInt() % width, rand.nextInt() % height, rand.nextInt() % 10, rand.nextInt() % 10);
                }

                // Line
                int centerX = width / 2, centerY = height / 2;
                for (int i = 0; i < noiseCnt; i++) {
                    int randX = rand.nextInt() % centerX, randY = rand.nextInt() % centerY;
                    g2d.drawLine(randX, randY, randX + rand.nextInt() % 100, randY + rand.nextInt() % 100);
                }

                g2d.setTransform(old);
            }


        } finally {
            g2d.dispose();

            try (ServletOutputStream out = resp.getOutputStream()) {
                ImageIO.write(image, "png", out);
                out.flush();
            }
            // 把正确验证码放到Session里面
            req.getSession().setAttribute("captcha", curCode);
        }
    }

    private String genCode(int len) {
        StringBuilder sb = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < len; i++) {
            char c = text.charAt(rand.nextInt(text.length()));
            if (c >= 'a' && c <= 'z') {
                // 如果是字母 随机大写
                if (rand.nextFloat() <= 0.3f)
                    c = (char) (c - ('a' - 'A'));
            }
            sb.append(c);
        }

        return sb.toString();
    }
}
