package com.kendia.biblio_app.services.interfaces;

import com.kendia.biblio_app.dtos.BookDto;

import java.util.List;
import java.util.Optional;

public interface BookService {

   BookDto create(BookDto bookDto);
   BookDto update(long id,BookDto bookDto);
   List<BookDto> findAll();
   Optional<BookDto> findById(long id);
   String deleteById(long id);
   String deleteAll();

}
