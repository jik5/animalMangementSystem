package com.lcu.mapper;

import com.lcu.bean.Order;
import com.lcu.bean.OrderDTO;
import com.lcu.bean.OrderItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderMapper {
    int addOrder(Order order);

    int addItems(@Param("list") List<OrderItem> carList, @Param("oid") int id);

    List<OrderDTO> getAllOrder(Integer uid);
}
