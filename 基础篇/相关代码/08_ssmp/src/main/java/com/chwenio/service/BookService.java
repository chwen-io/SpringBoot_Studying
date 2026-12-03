package com.chwenio.service;

import com.chwenio.doMain.Book;

import java.util.List;

public interface BookService {
    Boolean save(Book book);

    Boolean update(Book book);

    Boolean deleteById(Integer id);

    Book getById(Integer id);

    List<Book> getAll();
}
