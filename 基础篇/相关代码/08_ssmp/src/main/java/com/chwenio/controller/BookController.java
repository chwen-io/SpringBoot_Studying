package com.chwenio.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.chwenio.controller.utils.R;
import com.chwenio.doMain.Book;
import com.chwenio.service.BookServiceByMyBatisPlus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookServiceByMyBatisPlus bookServiceByMyBatisPlus;

    @GetMapping
    public R getAll(){
        return new R(true,bookServiceByMyBatisPlus.list());
    }

    @PostMapping
    public R save(@RequestBody Book book){
        return new R(bookServiceByMyBatisPlus.save(book));
    }

    @PutMapping
    public R update(@RequestBody Book book){
        return new R(bookServiceByMyBatisPlus.updateById(book));
    }

    @DeleteMapping("/{id}")
    public R delete(@PathVariable("id") Integer id){
        return new R(bookServiceByMyBatisPlus.removeById(id));
    }

    @GetMapping("/{id}")
    public R getById(@PathVariable("id") Integer id){
        return new R(true,bookServiceByMyBatisPlus.getById(id));
    }

//    @GetMapping("/{current}/{size}")
//    public R getpage(@PathVariable("current") Integer current, @PathVariable("size") Integer size){
//        IPage<Book> page = bookServiceByMyBatisPlus.getPage(current, size);
//        if(current> page.getPages()){
//            page = bookServiceByMyBatisPlus.getPage((int) page.getCurrent(), size);
//        }
//        return new R(true,page);
//    }

    @GetMapping("/{current}/{size}")
    public R getpage(@PathVariable("current") Integer current, @PathVariable("size") Integer size,Book book){
        IPage<Book> page = bookServiceByMyBatisPlus.getPage(current, size, book);
        if (page.getPages() > 0 && current > page.getPages()) {
            page = bookServiceByMyBatisPlus.getPage((int) page.getPages(), size, book);
        }
        return new R(page!=null,page);
    }
}
