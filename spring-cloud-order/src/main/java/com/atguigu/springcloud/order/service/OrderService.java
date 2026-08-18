package com.atguigu.springcloud.order.service;

import com.atguigu.springcloud.order.entities.Order;

public interface OrderService {
    /**
     * 根据id查询订单
     * @param orderId
     * @return
     */
    Order findOrderByOrderId(Long orderId);
}
