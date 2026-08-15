package com.hmall.api.client;

import com.hmall.api.config.DefaultFeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
// 微服务代理客户端，相当于伪http客户端
@FeignClient(value = "cart-service",configuration = DefaultFeignConfig.class)
public interface CartClient {

    /**
     * 批量删除购物车中商品
     * @param ids
     */
    @DeleteMapping("/carts")
    void removeByItemIds(@RequestParam("ids") List<Long> ids);
}
