package com.yujia.rpc.protocol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data // 自动生成 getter, setter, toString, equals, hashCode
@Builder
@AllArgsConstructor // 自动生成全参构造函数
@NoArgsConstructor //自动生成无参构造函数
public class RpcRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private long requestId;
    /**
     * 服务接口名
     */
    private String serviceName;

    /**
     * 方法名
     */
    private String methodName;

    /**
     * 参数类型数组
     */
    private Class<?>[] parameterTypes;

    /**
     * 参数值数组
     */
    private Object[] parameters;
    
}
