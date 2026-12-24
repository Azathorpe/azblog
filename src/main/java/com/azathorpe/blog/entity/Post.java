package com.azathorpe.blog.entity;

import com.azathorpe.blog.entity.dto.PostDTO;
import com.azathorpe.blog.utils.anno.Column;
import com.azathorpe.blog.utils.anno.Entity;
import com.azathorpe.blog.utils.anno.Id;

import java.sql.Timestamp;
import java.time.Instant;

@Entity(schema = "post")
public class Post extends FastParse<Post> {
    @Id
    int id;
    @Column(name = "authorid")
    int authorId;
    @Column(name = "title")
    String title;
    @Column(name = "content")
    String content;
    @Column(name = "createat")
    Timestamp createAt;
    @Column(name = "updateat")
    Timestamp updateAt;

    public Post() {
        super(Post.class);
        setCreateAt();
    }

    public Post(Class<Post> entityClass, int id, int authorId, String title, String content, Timestamp createAt, Timestamp updateAt) {
        super(entityClass);
        this.id = id;
        this.authorId = authorId;
        this.title = title;
        this.content = content;
        this.createAt = createAt;
        this.updateAt = updateAt;
    }

    public Post(PostDTO postDTO) {
        super(Post.class);
        this.title = postDTO.getTitle();
        this.content = postDTO.getContent();

        setCreateAt();
    }

    public void setCreateAt() {
        // create time
        this.createAt = Timestamp.from(Instant.now());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Timestamp getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Timestamp createAt) {
        this.createAt = createAt;
    }

    public Timestamp getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Timestamp updateAt) {
        this.updateAt = updateAt;
    }
}
