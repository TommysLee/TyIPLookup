package com.ty.service;

import com.ty.utils.ip.IPLocation;

/**
 * IP归属地查询业务逻辑接口
 *
 * @Author Tommy
 * @Date 2022/10/23
 */
public interface LookupService {

    IPLocation lookup(String ip) throws Exception;
}
