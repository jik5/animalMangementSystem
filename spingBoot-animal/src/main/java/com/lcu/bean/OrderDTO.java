package com.lcu.bean;

import lombok.Data;

import java.util.List;

@Data
public class OrderDTO extends Order {

    private List<OrderItem> orderItems;
}
