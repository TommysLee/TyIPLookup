package com.ty.controller;

import com.ty.model.AjaxResult;
import com.ty.service.LookupService;
import com.ty.utils.WebIpUtil;
import com.ty.utils.ip.IPSeeker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * IP归属地查询Controller
 *
 * @Author Tommy
 * @Date 2022/10/23
 */
@RestController
@Slf4j
public class LookupController {

    @Autowired
    private LookupService lookupService;

    /**
     * 查询IP归属地
     */
    @RequestMapping("/ip/lookup")
    public AjaxResult lookup(@RequestParam String ip) throws Exception {
        ip = WebIpUtil.checkIP(ip)? ip : WebIpUtil.getClientIP();
        log.info("待解析IP: " + ip);
        return AjaxResult.success(lookupService.lookup(ip));
    }

    /**
     * 获取IP库版本
     */
    @RequestMapping("/ip/version")
    public AjaxResult version() throws Exception {
        Object version = IPSeeker.getInstance().version();
        return AjaxResult.success(version);
    }
}
