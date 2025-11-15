package com.yujia.rpc.api;

public interface UserService {
    /**根据用户id获取用户信息
     * @param id 用户id
     * @return 用户信息
     */
    User getUserById(int id);
    
}
