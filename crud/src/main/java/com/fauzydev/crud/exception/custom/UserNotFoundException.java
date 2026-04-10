package com.fauzydev.crud.exception.custom;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(){
        super("Usuario não encontrado");
    }
}
