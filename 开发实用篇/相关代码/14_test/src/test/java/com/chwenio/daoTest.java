package com.chwenio;

import com.chwenio.dao.BookDao;
import com.chwenio.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@Rollback
public class daoTest {

    @Autowired
    private BookDao bookDao;

    @Test
    public void daotest(){
        Book book = new Book();
        book.setId(13216546);
        book.setName("AA");
        book.setType("BB");
        book.setDescription("CC");
        bookDao.insert(book);
    }
}
