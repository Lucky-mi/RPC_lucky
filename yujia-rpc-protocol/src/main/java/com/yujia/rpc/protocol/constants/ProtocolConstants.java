package com.yujia.rpc.protocol.constants;

public final class ProtocolConstants {
    /**
     * RPC常量定义
     * MagicNumber(4byte) + MessageType(1byte) + SerializerType(1byte) + RequestID(8byte) +DataLength(4byte) + Data(byte[])
     */
    public static final int MAGIC_NUMBER = 0xCAFEBABE;
    public static final byte MSG_TYPE_REQUEST = 1;
    public static final byte MSG_TYPE_RESPONSE = 2;
    public static final int HEAD_LENGTH=18;
    public static final byte SERIALIZER_TYPE_KRYO=1;
    private ProtocolConstants() {
        /**
         * 防止实例化，外部代码不能new ProtocolConstants()
         */
    }
}
