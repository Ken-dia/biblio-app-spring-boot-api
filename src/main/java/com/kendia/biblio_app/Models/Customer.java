package com.kendia.biblio_app.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table( name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    @Column(name = "phone_number")
    private String phoneNumber;
}
