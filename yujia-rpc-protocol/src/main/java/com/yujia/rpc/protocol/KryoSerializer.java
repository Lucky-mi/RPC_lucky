package com.yujia.rpc.protocol;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;
/**
 * Kryo序列化器
 */
public class KryoSerializer implements Serializer{
    //确保kryo是线程安全
    //ThreadLocal为每个线程提供独立的Kryo实例
    private final ThreadLocal<Kryo> kryoThreadLocal = ThreadLocal.withInitial(() -> {
        Kryo kryo = new Kryo();
        kryo.register(RpcRequest.class);
        kryo.register(RpcResponse.class);
        kryo.setRegistrationRequired(false);
        return kryo;
    });
    @Override
    public byte[] serialize(Object obj) {
        try (ByteArrayOutputStream bos=new ByteArrayOutputStream();
            Output output = new Output(bos)){
            Kryo kryo = kryoThreadLocal.get();
            kryo.writeObject(output, obj);
            output.flush();
            return bos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("serialize error",e);
        }

        }
        @Override
        public <T> T deserialize(byte[] bytes, Class<T> clazz) {
            try (
                ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
                Input input = new Input(bis)
            )
            {
                Kryo kryo = kryoThreadLocal.get();
                return kryo.readObject(input, clazz);
                
            } catch (Exception e) {
                throw new RuntimeException("Kryo deserialize failed",e);
            }
    
}
}
