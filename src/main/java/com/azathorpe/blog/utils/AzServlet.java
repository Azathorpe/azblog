package com.azathorpe.blog.utils;

import com.alibaba.fastjson2.JSON;
import com.azathorpe.blog.utils.anno.RoutePath;
import com.azathorpe.blog.utils.anno.web.GET;
import com.azathorpe.blog.utils.anno.web.POST;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.util.HashMap;


/**
 * @author Azathorpe
 */
public abstract class AzServlet extends HttpServlet {
    private final HashMap<String, Route> dispatcher = new HashMap<>();

    /**
     * 自动加载子类的所有Route Class
     */
    @Override
    public void init() throws ServletException {
        for (Class<?> clazz : this.getClass().getDeclaredClasses()) {
            RoutePath rp = clazz.getAnnotation(RoutePath.class);
            if (rp == null) continue;
            try {
                Constructor<?> ctor = clazz.getDeclaredConstructor(this.getClass());
                ctor.setAccessible(true);
                Route route = (Route) ctor.newInstance(this);
                dispatcher.put(rp.path(), route);
            } catch (ReflectiveOperationException e) {
                throw new ServletException(e);
            }
        }
    }

    /**
     * 分发
     * @param method {@link POST} {@link GET}
     */
    public void dispatch(HttpServletRequest req,
                         HttpServletResponse resp,
                         Class<? extends Annotation> method)
            throws ServletException, IOException {
        Route route = dispatcher.get(req.getPathInfo());
        if (route != null && route.getClass().getDeclaredAnnotation(method) != null) {
            route.invoke(req, resp);
        }else{
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    public void writeJson(HttpServletResponse resp, Result<?> result){
        try(PrintWriter out = resp.getWriter()){
            out.println(JSON.toJSONString(result));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Deprecated
    public void postDispatch(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 判断方法是否匹配
        if (dispatcher.get(req.getPathInfo()).getClass().getDeclaredAnnotation(POST.class) != null)
            dispatcher.get(req.getPathInfo()).invoke(req, resp);
        else
            throw new ServletException("POST Route not found");
    }

    @Deprecated
    public void getDispatch(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 判断方法是否匹配
        if (dispatcher.get(req.getPathInfo()).getClass().getDeclaredAnnotation(GET.class) != null)
            dispatcher.get(req.getPathInfo()).invoke(req, resp);
        else
            throw new ServletException("GET Route not found");
    }
}
