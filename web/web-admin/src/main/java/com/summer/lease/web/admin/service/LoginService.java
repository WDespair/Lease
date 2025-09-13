package com.summer.lease.web.admin.service;

import com.summer.lease.web.admin.vo.login.CaptchaVo;
import com.summer.lease.web.admin.vo.login.LoginVo;
import com.summer.lease.web.admin.vo.system.user.SystemUserInfoVo;

public interface LoginService {

    CaptchaVo getCaptcha();

    String login(LoginVo loginVo);

    SystemUserInfoVo getLoginUserInfoById(Long userId);
}
