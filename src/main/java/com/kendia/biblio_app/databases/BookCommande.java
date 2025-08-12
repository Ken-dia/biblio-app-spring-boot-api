package com.kendia.biblio_app.databases;

import com.kendia.biblio_app.dtos.BookDto;
import com.kendia.biblio_app.services.interfaces.BookService;
import org.springframework.stereotype.Component;

@Component
public class BookCommande {
    final private BookService bookService;
    public BookCommande(BookService bookService) {
        this.bookService = bookService;
    }

    public void saveBook() {
        this.bookService.deleteAll();
        BookDto bookDto1 = BookDto.builder()
                .title("Sous l'orage")
                .description("Sous l'orage de mariam ba")
                .nbrDisponible(20)
                .nbrTotal(20)
                .build();
        BookDto bookDto2 = BookDto.builder()
                .title("L'enfant noir")
                .description("L'enfant noir de camara laye")
                .nbrDisponible(16)
                .nbrTotal(16)
                .build();

        this.bookService.create(bookDto1);
        this.bookService.create(bookDto2);
    }
}
