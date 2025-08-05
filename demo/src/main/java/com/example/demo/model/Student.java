package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Entity
@Data
@Table(name = "STUDENT")
public class Student {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",nullable = false)
    @NotNull
    @Valid
    private String name;

    @Column(name = "roll_Number",nullable = false)
    @NotNull
    @Valid
    private String rollNumber;

    @Column(name = "branch",nullable = false)
    @NotNull
    @Valid
    private String branch;
}
