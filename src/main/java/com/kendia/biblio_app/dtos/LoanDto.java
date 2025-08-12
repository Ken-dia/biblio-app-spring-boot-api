package com.kendia.biblio_app.dtos;

import com.kendia.biblio_app.Models.Book;
import com.kendia.biblio_app.Models.Customer;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.sql.Date;

@Data
@Builder
public class LoanDto {

    private long id;

    private Date dateEmprunt;

    private Date dateRetourEstimer;

    private Date dateRetour;

    private Customer customer;

    private Book book;

}
