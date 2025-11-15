package com.yujia.rpc.transport.codec;

import com.yujia.rpc.protocol.Serializer;
import com.yujia.rpc.protocol.ProtocolCpnstants;
import com.yujia.rpc.protocol.RpcRequest;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/**
 * RPC请求编码器
 * 负责将RpcRequest\RpcResponse对象转换成字节流，并写入到ByteBuf中，用于网络传输。
*象编码为字节流进行网络传输
 */

public class RpcEncoder extends MessageToByteEncoder<Object> {
    private final Serializer serializer;

    public RpcEncoder(Serializer serializer) {
        this.serializer = serializer;
    }
    /**
     * 
     * @param ctx Nrtty的上下文
     * @param msg
     * @param out Netty的ByteBuf，用于写入编码后的字节数据
     * @throws Exception
     */

    @Override
    protected void encode(ChannelHandlerContext ctx, Object msg, ByteBuf out) throws Exception {

        //写入魔数
        out.writeInt(ProtocolConstants.MAGIC_NUMBER);
        if(msg instanceof RpcRequest){
            out.writeByte(ProtocolConstants.MSG_TYPE_REQUEST);
        }else{
            out.writeByte(ProtocolConstants.MSG_TYPE_RESPONSE);
        }
        //序列化对象
        byte[] data = serializer.serialize(msg);
        //写入序列化算法标识
        out.writeByte(ProtocolConstants.SERIALIZER_TYPE_KRYO);
        //写入请求ID
        long requestId=(msg instanceof RpcRequest)?
            ((RpcRequest)msg).getRequestId():
            ((RpcResponse)msg).getRequestId();
        out.writeLong(requestId);
        //写入数据长度
        out.writeInt(data.length);
        //写入数据内容
        out.writeBytes(data);
    }
    
}
    