package com.dictionary.interfaces.controller;

import com.dictionary.application.service.AuthAppService;
import com.dictionary.common.result.Result;
import com.dictionary.common.result.ResultCode;
import com.dictionary.domain.model.User;
import com.dictionary.infrastructure.security.JwtTokenProvider;
import com.dictionary.interfaces.dto.LoginRequest;
import com.dictionary.interfaces.dto.LoginResult;
import com.dictionary.interfaces.dto.RegisterRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证接口
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthAppService authAppService;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<LoginResult> login(@Valid @RequestBody LoginRequest request) {
        User user = authAppService.login(request.getUsername(), request.getPassword());

        String accessToken = jwtTokenProvider.generateAccessToken(user.getId(), user.getUsername());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getId(), user.getUsername());

        LoginResult loginResult = LoginResult.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(7200L)
                .userId(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .build();

        return Result.success("登录成功", loginResult);
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody RegisterRequest request) {
        String nickname = request.getNickname() != null ? request.getNickname() : request.getUsername();
        User user = authAppService.register(request.getUsername(), request.getPassword(), nickname);
        log.info("新用户注册成功: userId={}, username={}", user.getId(), user.getUsername());
        return Result.success("注册成功", null);
    }
}
