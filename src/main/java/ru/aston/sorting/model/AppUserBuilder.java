package ru.aston.sorting.model;

public class AppUserBuilder {
    private String name;
    private String password;
    private String email;

    public AppUserBuilder name(String name) {
        this.name = name;
        return this;
    }

    public AppUserBuilder password(String password) {
        this.password = password;
        return this;
    }

    public AppUserBuilder email(String email) {
        this.email = email;
        return this;
    }

    public AppUser build() {
        return new AppUser(name, password, email);
    }
}
