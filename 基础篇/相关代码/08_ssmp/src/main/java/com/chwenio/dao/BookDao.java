package com.chwenio.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.chwenio.doMain.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface BookDao extends BaseMapper<Book> {

}
