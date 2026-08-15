package com.hmall.api.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

// 微服务代理客户端，相当于伪http客户端
@FeignClient(value = "user-service")
public interface UserClient {

    /**
     * 扣减余额
     * @param pw 密码
     * @param amount 金额
     */
    @PutMapping("/users/money/deduct")
    void deductMoney(@RequestParam("pw") String pw, @RequestParam("amount") Integer amount);
}
