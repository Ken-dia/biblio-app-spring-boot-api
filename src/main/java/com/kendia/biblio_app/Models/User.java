package com.kendia.biblio_app.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table( name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    private String password;
}