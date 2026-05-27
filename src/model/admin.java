package model;

import users.Person;

public class admin extends Person {

    public admin(String username) {

        super(username);
    }

    @Override
    public void role() {

        System.out.println("Welcome Admin : " + username);
    }
}