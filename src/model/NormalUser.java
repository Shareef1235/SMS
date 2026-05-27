package model;

import users.Person;

public class NormalUser extends Person {

    public NormalUser(String username) {

        super(username);
    }

    @Override
    public void role() {

        System.out.println("Welcome User : " + username);
    }
}