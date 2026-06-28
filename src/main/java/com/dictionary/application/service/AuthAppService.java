package com.dictionary.application.service;

import com.dictionary.domain.model.User;
import com.dictionary.domain.service.UserDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 认证应用服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthAppService {

    private final UserDomainService userDomainService;

    /**
     * 用户登录
     */
    public User login(String username, String password) {
        log.info("用户登录: {}", username);
        return userDomainService.authenticate(username, password);
    }

    /**
     * 用户注册
     */
    public User register(String username, String password, String nickname) {
        log.info("用户注册: {}", username);
        return userDomainService.register(username, password, nickname);
    }
}
