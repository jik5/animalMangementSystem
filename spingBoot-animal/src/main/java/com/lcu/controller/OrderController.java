
package com.lcu.controller;

import com.lcu.bean.*;
import com.lcu.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    StringRedisTemplate redisTemplate;

    @Autowired
    OrderService orderService;

    @PostMapping("/addCart")
    public JsonResponse addCart(@RequestBody Cart cart){
        String key = "animal";
        if(redisTemplate.opsForHash().hasKey(key,cart.getUserId()+"")){
            redisTemplate.opsForHash().delete(key,cart.getUserId()+"");
        }
        redisTemplate.opsForHash().put(key,cart.getUserId()+"",cart.getCartList());

        return Result.success();
    }
    @GetMapping("/getCartList")
    public JsonResponse getCartList(Integer userId){
        String key = "animal";

        Object o = redisTemplate.opsForHash().get(key, userId + "");

        return Result.success(o);
    }

    @PostMapping("/addOrder")
    public JsonResponse addOrder(@RequestBody OrderVO orderVO){
       int i =  orderService.addOrder(orderVO);
       if(i > 0)return Result.success();
       return Result.error();
    }

    @GetMapping("/getAllOrder")
    public JsonResponse getAllOrder(@RequestParam(required = false,defaultValue = "1")Integer pageNum,
                                    @RequestParam(required = false,defaultValue = "6")Integer pageSize,Integer uid){
        Page<OrderDTO> orderDTOList =  orderService.getAllOrder(pageNum,pageSize,uid);
        return Result.success(orderDTOList);
    }


}
