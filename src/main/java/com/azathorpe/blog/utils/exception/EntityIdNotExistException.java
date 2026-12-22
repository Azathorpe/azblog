package com.azathorpe.blog.utils.exception;

public class EntityIdNotExistException extends RuntimeException {
    public EntityIdNotExistException(String message) {
        super(message);
    }
}
