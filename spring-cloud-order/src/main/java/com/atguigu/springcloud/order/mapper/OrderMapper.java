package com.atguigu.springcloud.order.mapper;

import com.atguigu.springcloud.order.entities.Order;

public interface OrderMapper {
    Order findOrderByOrderId(Long orderId);
}
