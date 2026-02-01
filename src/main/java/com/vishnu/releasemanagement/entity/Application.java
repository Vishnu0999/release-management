package com.vishnu.releasemanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;
@Entity
@Table(name="applications")

public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Size(max=80)
    @Column(nullable = false,unique = true,length=80)
    private String name;
    @Size(max=200)
    @Column(length = 200)
    private String description;
    @Column(nullable = false,updatable = false)
    private Instant createdAt= Instant.now();
    public Application(){}
    public Application(String name,String description){
        this.name=name;
        this.description=description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
