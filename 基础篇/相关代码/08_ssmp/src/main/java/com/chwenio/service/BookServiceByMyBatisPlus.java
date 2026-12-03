package com.chwenio.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.spring.service.IService;
import com.chwenio.doMain.Book;

public interface BookServiceByMyBatisPlus extends IService<Book> {
    IPage<Book> getPage(Integer currentPage, Integer pageSize);

    IPage<Book> getPage(Integer currentPage, Integer pageSize,Book book);
}
