package com.atguigu.springcloud.user.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.atguigu.springcloud.user.entities.User;
import com.atguigu.springcloud.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

// 配置热刷新功能，当配置中心的配置发生变化时，会自动刷新到本地环境
@RefreshScope
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Value("${server.port}")
    private String port;

    @Value("${my.config}")
    private String myConfig;


    /**
     * sentinel资源注解
     *  value：资源名称
     *  blockHandler：设置违反规则时调用的降级方法
     *  blockHanderClass：设置违反规则时包含降级方法的类
     *  fallback：异常时调用的方法
     *  fallbackClass：异常时包含调用方法的类
     */
    @SentinelResource(value = "hotKey",blockHandler = "findUserByUserId_blockHandler",fallback = "findUserByUserId_fallback")
    @GetMapping("/findUserByUserId/{userId}")
    public User findUserByUserId(@PathVariable Long userId ,@RequestHeader(required = false) String hobby) {
        System.out.println("hobby = " + hobby);
        System.out.println("myConfig = " + myConfig);
        User userByUserId = userService.findUserByUserId(userId);
        userByUserId.setPort(port);
        return userByUserId;
    }

    /**
     * findUserByUserId违反规则时的降级方法(兜底方法)
     * 要求：
     *    返回值，参数类型，个数与业务方法一致，同时要多一个BlockException参数
     * @param userId
     * @param hobby
     * @return
     */
    public User findUserByUserId_blockHandler(@PathVariable Long userId , @RequestHeader(required = false) String hobby, BlockException blockException) {
        System.out.println("e.getClass().getName() = " + blockException.getClass().getName());
        User user = new User();
        user.setUserName("发生了服务降级");
        return user;
    }


    /**
     * findUserByUserId异常时调用方法(兜底方法)
     * 要求：
     *    返回值，参数类型，个数与业务方法一致，同时要多一个Throwable参数
     * @param userId
     * @param hobby
     * @return
     */
    public User findUserByUserId_fallback(@PathVariable Long userId , @RequestHeader(required = false) String hobby, Throwable throwable) {
        System.out.println("throwable.getClass().getName() = " + throwable.getClass().getName());
        User user = new User();
        user.setUserName("方法执行出现了异常");
        return user;
    }

    @GetMapping("/getUserByUserName")
    public String findUserByUserName(@RequestHeader(required = false) String hobby) {
        System.out.println("测试流控关联模式");
        return "测试流控关联模式";

    }
}
