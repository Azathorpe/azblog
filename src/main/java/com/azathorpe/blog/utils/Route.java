package com.azathorpe.blog.utils;


import com.azathorpe.blog.utils.anno.RoutePath;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RoutePath(path = "/")
public interface Route {
    void invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException;
}
