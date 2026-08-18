package com.atguigu.springcloud.order.controller;

import com.atguigu.springcloud.order.entities.Order;
import com.atguigu.springcloud.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/findOrderByOrderId/{orderId}")
    public Order findOrderByOrderId(@PathVariable Long orderId, @RequestHeader(required = false) String hobby) {
        System.out.println("hobby = " + hobby);
        return orderService.findOrderByOrderId(orderId);
    }
}
