package com.kendia.biblio_app.mappers;

import com.kendia.biblio_app.Models.Book;
import com.kendia.biblio_app.dtos.BookDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toBookDto(Book book);
    Book toBook(BookDto bookDto);
}
