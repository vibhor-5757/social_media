package com.vibhor.RestApi.RestApi.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.util.List;

@Entity
public class UserRoles {
    @Id
    private int id;

    @ManyToOne(targetEntity = UserAuth.class)
    @JsonBackReference
    private List<String> roles;

    public UserRoles(int id, List<String> roles) {
        this.id = id;
        this.roles = roles;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
