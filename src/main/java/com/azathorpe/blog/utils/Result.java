package com.azathorpe.blog.utils;

public class Result<T> {
    T obj;
    String msg;
    String comment;
    boolean status;

    public Result() {
    }

    public Result(T obj, String msg, String comment, boolean status) {
        this.obj = obj;
        this.msg = msg;
        this.comment = comment;
        this.status = status;
    }

    public static <T> Result<T> ok() {
        return ok(null);
    }

    public static <T> Result<T> ok(T obj) {
        return ok(obj, "");
    }

    public static <T> Result<T> ok(T obj, String msg) {
        return new Result<T>(obj, msg, null, true);
    }

    public static <T> Result<T> ok(String msg) {
        return Result.ok(null, msg);
    }

    public static <T> Result<T> fail() {
        return fail(null);
    }

    public static <T> Result<T> fail(T obj) {
        return fail(obj, "");
    }

    public static <T> Result<T> fail(T obj, String msg) {
        return new Result<T>(obj, msg, null, false);
    }

    public static <T> Result<T> fail(String msg) {
        return new Result<T>(null, msg, null, false);
    }

    public T getObj() {
        return obj;
    }

    public void setObj(T obj) {
        this.obj = obj;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
