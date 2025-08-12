package com.kendia.biblio_app.dtos;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerDto {
    private long id;

    private String name;

    private String email;

    private String phoneNumber;

}
