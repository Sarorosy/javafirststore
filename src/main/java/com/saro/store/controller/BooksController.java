package com.saro.store.controller;

import com.saro.store.entity.Book;
import com.saro.store.repository.BookRepository;
import com.saro.store.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BookService bookService;

    public BooksController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    @PostMapping
    public Book addBook(@RequestBody Book book){
       return bookService.saveBook(book);
    }

    @GetMapping("/{id}")
    public  Book getBookById(@PathVariable Integer id){
        return bookService.getBookById(id);
    }

}
