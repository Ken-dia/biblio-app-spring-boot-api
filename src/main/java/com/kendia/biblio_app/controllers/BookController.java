package com.kendia.biblio_app.controllers;

import com.kendia.biblio_app.dtos.BookDto;
import com.kendia.biblio_app.services.interfaces.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {
    final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookDto> findAll() {
        return bookService.findAll();
    }

    @PostMapping
    public BookDto create(@RequestBody BookDto bookDto) {
        return bookService.create(bookDto);
    }

    @PutMapping("/update")
    public BookDto update(@RequestParam long id,@RequestBody BookDto bookDto) {
        return bookService.update(id, bookDto);
    }

    @GetMapping("/findById")
    public Optional<BookDto> findById(@RequestParam long id) {
        return bookService.findById(id);
    }

    @DeleteMapping("deleteById")
    public String deleteById(@RequestParam long id) {
        bookService.deleteById(id);
        return "redirect:/books";
    }

}
