package com.vibhor.RestApi.RestApi.Models;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="user_auth")
public class UserAuth {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable=false)
    private String Password;

    @OneToMany(mappedBy = "id")
    private List<String> roles;

    @OneToOne(mappedBy = "UserAuth", cascade = CascadeType.ALL)
    private User user;

    public UserAuth() {
    }

    public UserAuth(int id, String username, String password, User user) {
        this.id = id;
        this.username = username;
        Password = password;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
