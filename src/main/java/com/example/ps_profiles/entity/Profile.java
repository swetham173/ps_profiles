package com.example.ps_profiles.entity;


import jakarta.persistence.*; //They help Java communicate with the database.
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "profiles")
@Data

public class Profile {

    @Id //primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate dateOfBirth;

}