package com.kendia.biblio_app.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookDto {

    private Long id;

    private String title;

    private String description;

    private Integer nbrDisponible;


    private Integer nbrTotal;
}
