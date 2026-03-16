package com.ishikadhoble.BlogRestApi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "users"
)

public class User {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    private String name;
    @Column(nullable = false , unique = true)
    private String email;

    @Column(nullable = false , unique = true)
    private String username;

    private Set<Role> roles;


}
