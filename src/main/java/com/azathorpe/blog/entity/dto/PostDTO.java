package com.azathorpe.blog.entity.dto;

import com.azathorpe.blog.entity.FastParse;
import com.azathorpe.blog.utils.anno.Column;

public class PostDTO extends FastParse<PostDTO> {
    String title;
    String content;

    public PostDTO() {
        super(PostDTO.class);
    }

    public PostDTO(String title, String content) {
        super(PostDTO.class);
        this.title = title;
        this.content = content;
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
}
