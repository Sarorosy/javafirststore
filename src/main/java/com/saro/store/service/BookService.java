package com.saro.store.service;

import com.saro.store.entity.Book;
import com.saro.store.exception.BookNotFoundException;
import com.saro.store.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository ;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book saveBook(Book book){

        Book saved  =  bookRepository.save(book);
        if("error".equalsIgnoreCase(book.getTitle())){
            throw new RuntimeException("Forcing rollback!");
        }
        return saved;
    }

    @Transactional(readOnly = true)  // optimization for read-only
    public Book getBookById(Integer id) {
        return bookRepository.findById(id).orElseThrow(()-> new BookNotFoundException("Book Not found with Id "+ id));
    }

}
