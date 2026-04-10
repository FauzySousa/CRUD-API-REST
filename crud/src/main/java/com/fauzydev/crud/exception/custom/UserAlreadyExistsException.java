package com.fauzydev.crud.exception.custom;

public class UserAlreadyExistsException extends RuntimeException{

    public UserAlreadyExistsException() {
        super("Usuario ja existe");
    }
}
