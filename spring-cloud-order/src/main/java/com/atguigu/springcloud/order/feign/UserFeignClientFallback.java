package com.atguigu.springcloud.order.feign;
import com.atguigu.springcloud.user.entities.User;
import org.springframework.stereotype.Component;


@Component
public class UserFeignClientFallback implements UserFeignClient {
    @Override
    public User findUserByUserId(Long userId) {
        User user = new User();
        user.setUserName("远程调用微服务失败");
        return user;
    }
}
