package com.lcu.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Page <T>{
    private Integer pageNum;
    private Integer pageSize;
    private List<T> rows;
    private Long total;
}
