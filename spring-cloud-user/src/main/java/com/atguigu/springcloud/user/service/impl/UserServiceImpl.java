package com.atguigu.springcloud.user.service.impl;

import com.atguigu.springcloud.user.entities.User;
import com.atguigu.springcloud.user.mapper.UserMapper;
import com.atguigu.springcloud.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findUserByUserId(Long userId) {
        return userMapper.findUserByUserId(userId);
    }
}
