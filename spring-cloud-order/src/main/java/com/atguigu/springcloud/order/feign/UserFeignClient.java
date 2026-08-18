package com.atguigu.springcloud.order.feign;

import com.atguigu.springcloud.user.entities.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(value = "spring-cloud-user", fallback = UserFeignClientFallback.class)
@FeignClient(value = "spring-cloud-user", fallbackFactory = UserFeignClientFallbackFactory.class)
public interface UserFeignClient {
    @GetMapping("/api/user/findUserByUserId/{userId}")
    User findUserByUserId(@PathVariable Long userId);
}
