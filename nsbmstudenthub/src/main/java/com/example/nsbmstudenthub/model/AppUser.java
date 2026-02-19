package com.example.nsbmstudenthub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
@Getter
@Setter
@Entity
@Table(name="app_users")
public class AppUser {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name="user_roles",
            joinColumns=@JoinColumn(name="user_id"),
            inverseJoinColumns= @JoinColumn(name="role_id")
    )
    private Set<Role> roles;

    public AppUser(){
    }
    public AppUser(String username, String password, Set<Role> roles) {
        this.username=username;
        this.password=password;
        this.roles=roles;
    }
}
