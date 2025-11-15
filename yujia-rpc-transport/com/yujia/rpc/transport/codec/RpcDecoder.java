package com.yujia.rpc.transport.codec;

import com.yujia.rpc.protocol.RpcRequest;
import com.yujia.rpc.protocol.RpcResponse;
import com.yujia.rpc.protocol.Serializer;
import com.yujia.rpc.protocol.ProtocolCpnstants;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;

import java.util.List;

/**
 * RPC请求解码器 */
public class RpcDecoder extends ByteToMessageDecoder{
    private final Serializer serializer;
    public RpcDecoder(Serializer serializer) {
        this.serializer = serializer;
    }
    /**
     * @param ctx Netty的上下文
     * @param in Netty的ByteBuf，包含接收到的字节数据
     * @param out 用于存储解码后对象的列表
     */
    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        //严格按照写入的相反顺序读取
        
    }
}
