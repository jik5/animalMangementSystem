package com.lcu.bean;

import lombok.Data;

@Data
public class OrderItem {
    private int oid ;
    private String name;
    private String pic;
    private int num;
    private double price;
}
