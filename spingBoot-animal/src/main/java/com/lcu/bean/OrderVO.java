package com.lcu.bean;

import lombok.Data;

import java.util.List;

@Data
public class OrderVO {
    private int type;
    private int uid;
    private double sum;
    private List<OrderItem> carList;
}
