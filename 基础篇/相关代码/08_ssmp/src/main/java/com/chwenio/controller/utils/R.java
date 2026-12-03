package com.chwenio.controller.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class R {
    private boolean flag;
    private Object data;
    private String msg;

    public R(boolean flag){
        this.flag = flag;
    }

    public R(boolean flag, String msg){
        this.flag = flag;
        this.msg = msg;
    }

    public R(boolean flag, Object data){
        this.flag = flag;
        this.data = data;
    }

    public R(String msg){
        this.msg = msg;
        this.flag = false;
    }

}
