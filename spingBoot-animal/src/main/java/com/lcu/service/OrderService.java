package com.lcu.service;

import com.lcu.bean.OrderDTO;
import com.lcu.bean.OrderVO;
import com.lcu.bean.Page;

public interface OrderService {
    int addOrder(OrderVO orderVO);

    Page<OrderDTO> getAllOrder(Integer pageNum,Integer pageSize,Integer uid);
}
