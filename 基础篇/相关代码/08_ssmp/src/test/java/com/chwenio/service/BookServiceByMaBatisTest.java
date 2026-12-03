package com.chwenio.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BookServiceByMaBatisTest {

    @Autowired
    private BookServiceByMyBatisPlus bookServiceByMaBatisPlus;

    @Test
    void testGetById() {
        System.out.println(bookServiceByMaBatisPlus.getById(13));
    }
}
