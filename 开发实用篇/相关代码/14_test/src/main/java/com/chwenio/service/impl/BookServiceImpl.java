package com.chwenio.service.impl;

import com.chwenio.dao.BookDao;
import com.chwenio.domain.Book;
import com.chwenio.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    BookDao bookDao;

    @Override
    public boolean save(Book book) {
        return bookDao.insert(book)>0;//insert返回值是影响行数，大于零就说明插入成功了
    }
}
