package com.airtribe.learntrack.entity;

public class Trainer extends Person {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String batch;
    private boolean active;

    public Trainer(int id, String firstName, String lastName, String email) {
        super(id, firstName, lastName, email);
    }

    @Override
    public String getDisplayName() {
        return firstName + " " + lastName;
    }
}
