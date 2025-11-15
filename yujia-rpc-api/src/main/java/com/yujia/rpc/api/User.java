package com.yujia.rpc.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data // 自动生成 getter, setter, toString, equals, hashCode
@AllArgsConstructor // 自动生成全参构造函数
@NoArgsConstructor  // 自动生成无参构造函数
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    // 核心数据字段
    private int id;
    private String name;
}