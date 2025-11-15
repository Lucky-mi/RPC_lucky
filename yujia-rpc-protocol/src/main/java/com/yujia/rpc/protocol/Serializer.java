package com.yujia.rpc.protocol;
/**
 * 序列化接口
 */
public interface Serializer {
    /**
     * java对象序列化为字节数组
     * @param obj 待序列化对象
     * @return 字节数组
     */
    byte[] serialize(Object obj);
    /**
     * 字节数组反序列化为java对象
     * @param bytes 字节数组
     * @param clazz 目标对象类型
     * @param <T> 目标对象泛型
     * @return 反序列化得到的对象
     */
    <T> T deserialize(byte[] bytes, Class<T> clazz);
}
