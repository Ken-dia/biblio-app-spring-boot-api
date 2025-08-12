package com.kendia.biblio_app.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table( name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String description;
    @Column(name = "nbr_disponible")
    private Integer nbrDisponible;

    @Column(name = "nbr_total")
    private Integer nbrTotal;
}
