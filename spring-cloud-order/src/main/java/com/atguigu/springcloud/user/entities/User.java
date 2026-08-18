package com.atguigu.springcloud.user.entities;

import lombok.Data;

@Data
public class User {
    private Long id ;
    private String userName ;
    private String address ;
    private String port;
}