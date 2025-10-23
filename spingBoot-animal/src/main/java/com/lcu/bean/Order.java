package com.lcu.bean;

import lombok.Data;

@Data
public class Order {
    private int id;
    private String orderno;
    private String createTime;
    private int status;
    private int uid;
    private double sum;
    private int type;
}
