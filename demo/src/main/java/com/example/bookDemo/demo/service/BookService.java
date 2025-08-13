package com.example.bookDemo.demo.service;

import com.example.bookDemo.demo.dto.BookDTO;
import com.example.bookDemo.demo.entity.Book;

import java.util.List;

public interface BookService {

List<Book> getAllBooks();

Book save(Book book);

Book update(int id,Book book);

void delete(Book book);
}
