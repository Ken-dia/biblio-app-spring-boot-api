package com.kendia.biblio_app.services.imp;

import com.kendia.biblio_app.Models.Book;
import com.kendia.biblio_app.dtos.BookDto;
import com.kendia.biblio_app.mappers.BookMapper;
import com.kendia.biblio_app.repositories.BookRepository;
import com.kendia.biblio_app.services.interfaces.BookService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookServiceImp implements BookService {

    final private BookRepository bookRepository;
    final private BookMapper bookMapper;

    public BookServiceImp(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    private BookDto save(BookDto bookDto) {
        Book book = bookMapper.toBook(bookDto);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toBookDto(savedBook);
    }
    @Override
    public BookDto create(BookDto bookDto) {
        return save(bookDto);
    }

    @Override
    public BookDto update(long id, BookDto bookDto) {
        Optional<BookDto> bookDtoOptional = findById(id);

        if(bookDtoOptional.isPresent()) {
            BookDto newBookDto = bookDtoOptional.get();

            if(bookDto.getTitle() != null) {
                newBookDto.setTitle(bookDto.getTitle());
            }
            if(bookDto.getNbrDisponible() != null) {
              newBookDto.setNbrDisponible(bookDto.getNbrDisponible());
            }
            if(bookDto.getNbrTotal() != null) {
                newBookDto.setNbrTotal(bookDto.getNbrTotal());
            }
            return save(bookDto);
        }
        return null;
    }

    @Override
    public List<BookDto> findAll() {
        return bookRepository.findAll().stream().
                map(bookMapper::toBookDto)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<BookDto> findById(long id) {
        Optional<Book> bookOptional = bookRepository.findById(id);

        return bookOptional.map(book -> BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .description(book.getDescription())
                .nbrDisponible(book.getNbrDisponible())
                .nbrTotal(book.getNbrTotal())
                .build()
        );
    }

    @Override
    public String deleteById(long id) {
        bookRepository.deleteById(id);
        return "Votre livre est supprimé avec succès !";
    }

    @Override
    public String deleteAll() {
        bookRepository.deleteAll();
        return "la liste des livres a été supprimée";
    }
}
