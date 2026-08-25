package org.example;

public enum Credentials {

    USER("flagyana-202-4@mail.ru", "Password123");

    private final String email;
    private final String password;


    Credentials(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
