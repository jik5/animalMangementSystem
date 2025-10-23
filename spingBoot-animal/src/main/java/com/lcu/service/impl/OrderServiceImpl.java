package com.lcu.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lcu.bean.*;
import com.lcu.mapper.OrderMapper;
import com.lcu.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    OrderMapper orderMapper;

    @Transactional
    @Override
    public int addOrder(OrderVO orderVO) {
        Order order = new Order();
        String orderno = UUID.randomUUID().toString().replaceAll("-", "");
        order.setOrderno(orderno);
        order.setUid(orderVO.getUid());
        order.setSum(orderVO.getSum());
        order.setStatus(0);
        order.setType(orderVO.getType());
        int i =  orderMapper.addOrder(order);
        int z = orderMapper.addItems(orderVO.getCarList(),order.getId());
        return i + z;
    }

    @Override
    public Page<OrderDTO> getAllOrder(Integer pageNum,Integer pageSize,Integer uid) {
        PageHelper.startPage(pageNum,pageSize);
        List<OrderDTO> feedBackDTOS = orderMapper.getAllOrder(uid);
        PageInfo<OrderDTO> pageInfo = new PageInfo<>(feedBackDTOS);

        return new Page<>(pageInfo.getPageNum(),pageInfo.getPageSize(),pageInfo.getList(),pageInfo.getTotal());
    }
}
