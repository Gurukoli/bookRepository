package com.example.bookDemo.demo.controller;

import com.example.bookDemo.demo.dto.BookDTO;
import com.example.bookDemo.demo.entity.Book;
import com.example.bookDemo.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/bookName")
    public List<Book> GetBookName() {
        return bookService.getAllBooks();
    }

    @PutMapping("/updateBook")
    public Book updateBook(@RequestBody  BookDTO bookDTO){
        Book book = new Book();
        book.setBookNo(bookDTO.getBookNo());
        book.setBookPrice(bookDTO.getBookPrice());
        book.setBookName(bookDTO.getBookName());
        return bookService.update(bookDTO.getBookNo(), book);
    }

    @PostMapping("/saveBook")
    public Book saveBook(@RequestBody BookDTO bookDTO){
        Book book = new Book();
        book.setBookPrice(bookDTO.getBookPrice());
        book.setBookName(bookDTO.getBookName());
        return bookService.save(book);
    }

    @GetMapping(value = "/getData", produces = {"application/json", "application/txt"})
    public String getJson(){
        return "{\n" +
                "  \"bookPrice\": 1000,\n" +
                "  \"bookName\": 1999\n" +
                "}";
    }
}


