package com.ruoyi.api.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginBody;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ApiLoginController {

    /**
     * 微信登录示例
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody Map<String, String> loginBody) {
        String code = loginBody.get("code");
        // 这里应该是调用微信接口换取openid
        // String openid = wxService.getOpenId(code);
        String openid = "mock_openid_" + code;
        
        // 根据openid查询或创建会员
        // Member member = memberService.selectByOpenId(openid);
        
        // 生成Token
        String token = UUID.randomUUID().toString();
        
        Map<String, Object> ajax = new HashMap<>();
        ajax.put("token", token);
        return AjaxResult.success(ajax);
    }
}
