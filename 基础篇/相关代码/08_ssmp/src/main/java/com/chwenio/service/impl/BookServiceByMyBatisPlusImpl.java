package com.chwenio.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.chwenio.dao.BookDao;
import com.chwenio.doMain.Book;
import com.chwenio.service.BookServiceByMyBatisPlus;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceByMyBatisPlusImpl extends ServiceImpl<BookDao, Book> implements BookServiceByMyBatisPlus {

    @Autowired
    private BookDao bookDao;


    @Override
    public IPage<Book>  getPage(Integer currentPage, Integer pageSize) {
        return bookDao.selectPage(new Page<>(currentPage,pageSize),null);
    }

    @Override
    public IPage<Book> getPage(Integer currentPage, Integer pageSize, Book book) {
        IPage<Book> page = new Page<>(currentPage,pageSize);
        LambdaQueryWrapper<Book> lqw = new LambdaQueryWrapper<>();
        lqw.like(Strings.isNotEmpty(book.getName()), Book::getName, book.getName());
        lqw.like(Strings.isNotEmpty(book.getType()), Book::getType, book.getType());
        lqw.like(Strings.isNotEmpty(book.getDescription()), Book::getDescription, book.getDescription());
        return bookDao.selectPage(page,lqw);
    }
}
