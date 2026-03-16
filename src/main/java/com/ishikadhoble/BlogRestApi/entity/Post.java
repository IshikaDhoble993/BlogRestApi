package com.ishikadhoble.BlogRestApi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "posts"
)


public class Post {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @NotEmpty
    @Size( min=2 , message = " Title must be minimum of 2 charachters")
    @Column(name = "title" , nullable=false)
    private String title;

    @NotEmpty
    @Size( min=10 , message = " Description must be minimum of 10 charachters")
    @Column(name="description", nullable = false)

    private String description;
    @NotEmpty
    @Size( min=10 , message = " Content must be minimum of 10 charachters")
    @Column( name="content", nullable =false)
    private String content;

    @OneToMany(
            mappedBy = "post",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonIgnore
    private Set<Comment> comments = new HashSet<>();
}
