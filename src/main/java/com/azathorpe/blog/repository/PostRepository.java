package com.azathorpe.blog.repository;

import com.azathorpe.blog.entity.Post;
import com.azathorpe.blog.utils.Repository;

import java.lang.reflect.InvocationTargetException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PostRepository extends Repository<Post, Integer> {
    public PostRepository() {
        super(Post.class);
    }

    public List<Post> getAllPostsByAuthorId(int authorId) {
        ResultSet resultSet = null;
        try {
            resultSet = executeQuery("SELECT * FROM " + getSchemaName() + " WHERE authorid = ?", authorId);
            return parseAll(resultSet);
        } catch (SQLException | InvocationTargetException | NoSuchMethodException | InstantiationException |
                 IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
