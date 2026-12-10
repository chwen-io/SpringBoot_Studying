package com.chwenio.controller;

import com.chwenio.domain.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {

//    @GetMapping
//    public String getById(Integer id){
//        System.out.println("getById is running");
//        return "getById_is_running";
//    }

    @GetMapping
    public Book getBookById(Integer id){
        System.out.println("getBookById is running");
        Book book = new Book();
        book.setId(id);
        book.setName("AA");
        book.setType("BB");
        book.setDescription("CC");
        return book;
    }
}
