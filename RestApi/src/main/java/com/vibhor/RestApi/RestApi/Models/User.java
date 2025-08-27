package com.vibhor.RestApi.RestApi.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity(name="user_details")
public class User {
    @Id
    private int id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    @JsonIgnore
    private UserAuth userAuth;

//    @Size(min=2, message = "Name should have at least 2 characters")
    private String name;

//    @Past(message = "Birth date should be in the past")
    private LocalDate birthDate;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    @JsonManagedReference  tells jackson to serialize this. prevents infinite loops when used with @JsonBackReference on class.posts.user field which tell jackson to not serialize use this if you want to show the posts in /users. note that showing posts in users does not follow proper resfull principles.
    @JsonIgnore //used to tell jackson to ignore this as we dont want to show it in users.
    private List<Post> posts;

    public User() {
    }


    public User(int id, String name, LocalDate birthDate, UserAuth userAuth) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.userAuth = userAuth;
    }

    public UserAuth getUserAuth() {
        return userAuth;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }
}
