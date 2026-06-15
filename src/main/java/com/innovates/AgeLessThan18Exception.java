package com.innovates;

public class AgeLessThan18Exception extends RuntimeException{
    public AgeLessThan18Exception(String message) {
        super(message);
    }

}
