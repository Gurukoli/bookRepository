package com.example.bookDemo.demo.service.impl;

import com.example.bookDemo.demo.repository.BookRepository;
import com.example.bookDemo.demo.entity.Book;
import com.example.bookDemo.demo.exception.BookNotFoundException;
import com.example.bookDemo.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    BookRepository bookRepository;

    record Status(int id){}

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book update(int id, Book book) {
        return bookRepository.findById(id).map(
                book1 -> {book1.setBookName(book.getBookName());
                    return bookRepository.save(book1);
                }).orElseThrow( () -> new BookNotFoundException("Book not found id : "+ id));
    }

    @Override
    public void delete(Book book) {
        bookRepository.delete(book);
    }
}
