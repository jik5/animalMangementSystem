package com.lcu.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
/*
* @Data==>getter和setter 方法
* @AllArgsConstructor =>全参构造方法
* */
@Data
@AllArgsConstructor
public class JsonResponse<T> {
    private int code;
    private String msg;
    private T data;

}
