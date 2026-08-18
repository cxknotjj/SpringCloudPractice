package com.atguigu.springcloud.user.mapper;

import com.atguigu.springcloud.user.entities.User;

public interface UserMapper {
    User findUserByUserId(Long userId);
}
