package lk.jiat.wcd.model;

import java.io.Serializable;

public class User implements Serializable {

    public static final String USER = "USER";
    public static final String ADMIN = "ADMIN";

    private String id;
    private String username;
    private String password;
    private String email;
    private String contact;
    private String role;

    public User() {
    }

    public User(String id, String username, String password, String email, String contact, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.contact = contact;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
