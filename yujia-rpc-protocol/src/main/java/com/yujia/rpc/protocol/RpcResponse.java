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
public class RpcResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    /**响应ID*/
    private long requestId;

    private int code;
    /*返回结果*/
    private Object data;

    /*异常信息*/
    private String message;
    /** 
    *@param requestId 请求ID
    *@param data 返回结果
    *@return RpcResponse
    */
    public static RpcResponse success(long requestId, Object data) {
        return RpcResponse.builder()
            .requestId(requestId)
            .code(200)
            .message("success")
            .data(data)
            .build();
    }

    public static RpcResponse fail(long requestId, String message) {
        return RpcResponse.builder()
            .requestId(requestId)
            .code(500)
            .message("fail: " + message)
            .data(null)
            .build();
    }

}
