package com.atguigu.springcloud.user.service;

import com.atguigu.springcloud.user.entities.User;

public interface UserService {
    /**
     * 根据id查询用户
     * @param userId
     * @return
     */
    User findUserByUserId(Long userId);
}
