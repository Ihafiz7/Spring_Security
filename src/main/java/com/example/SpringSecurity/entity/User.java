package com.example.SpringSecurity.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.OffsetDateTime;
import java.util.Set;

@Entity
@Data

public class User {
    @Id
    @Column(nullable = false,updatable = false)
    private String userName;

    private String userFirstName;
    private String userLastname;

    private String password;

    @Column(nullable = false,unique = true)
    private String email;

    private Boolean enabled;

    private Boolean  credentialNonExpired;

    private Boolean accountNonExpired;

    private Boolean accountNoLocked;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "userrole",
            joinColumns = @JoinColumn(name = "user_name"),
            inverseJoinColumns = @JoinColumn(name = "role_name")
    )
   private Set<Role> roles;

    @CreatedDate
    @Column(nullable = false,updatable = false)
    private OffsetDateTime dateCreated;

    @LastModifiedDate
    @Column(nullable = false)
    private OffsetDateTime lastUpdated;

    public User(String userName, String password, String email) {
        this.userName = userName;
        this.password = password;
        this.email = email;
    }

    public User() {}

    @PrePersist
    void createdaT(){this.dateCreated= this.lastUpdated = OffsetDateTime.now();}

    @PreUpdate
    void updatedat(){this.lastUpdated = OffsetDateTime.now();}
}
