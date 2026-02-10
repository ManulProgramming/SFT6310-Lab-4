package com.example.lab_4.DTO;

import jakarta.validation.constraints.Pattern;

public class UserRequestDto {
    @Pattern(regexp="^[a-zA-Z0-9._-]{1,50}$", message="Username must only contain letters a-z, digits 0-9, underscore, dash or dot, and be no more than 50 characters long!")
    private String name;
    @Pattern(regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message="Invalid email address!")
    private String email;
    @Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&_-])(?=\\S+$).{8,}$", message="The password needs to be:" +
            "At least 8 characters long.\n" +
            "Contains at least one lowercase letter.\n" +
            "Contains at least one uppercase letter.\n" +
            "Contains at least one digit.\n" +
            "Contains at least one special character from the set @$!%*?&_-.\n" +
            "Without any whitespace. ")
    private String password;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
