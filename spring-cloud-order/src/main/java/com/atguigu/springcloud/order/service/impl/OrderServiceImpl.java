package com.atguigu.springcloud.order.service.impl;

import com.atguigu.springcloud.order.entities.Order;
import com.atguigu.springcloud.order.feign.UserFeignClient;
import com.atguigu.springcloud.order.mapper.OrderMapper;
import com.atguigu.springcloud.order.service.OrderService;
import com.atguigu.springcloud.user.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserFeignClient userFeignClient;

    @Override
    public Order findOrderByOrderId(Long orderId) {
        System.out.println("orderMapper.getClass().getName() = " + orderMapper.getClass().getName());
        Order orderByOrderId = orderMapper.findOrderByOrderId(orderId);
        //获取用户id
        Long userId = orderByOrderId.getUserId();
        //使用RestTemplate远程调用用户微服务根据用户id查询用户信息
//        User user = restTemplate.getForObject("http://spring-cloud-user/api/user/findUserByUserId/" + userId, User.class);
        //使用OpenFeign远程调用用户微服务根据用户id查询用户信息
        System.out.println("userFeignClient.getClass().getName() = " + userFeignClient.getClass().getName());
        User user = userFeignClient.findUserByUserId(userId);
        //将用户信息设置到订单中
        orderByOrderId.setUser(user);
        return orderByOrderId;
    }
}
