package com.hmall.common.config;

import com.hmall.common.interceptor.UserInfoInterceptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration      // 将当前对象当作一个配置对象放入容器
@ConditionalOnClass(DispatcherServlet.class)    // 条件装配， 只有当前包下有DispatcherServlet类时，才会加载MvcConfig类
// 这个类属于WebMvc，gateway微服务并没有引用这个包，所以不会装配这个类
public class MvcConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new UserInfoInterceptor());
    }
}