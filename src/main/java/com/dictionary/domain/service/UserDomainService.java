package com.dictionary.domain.service;

import com.dictionary.common.exception.BusinessException;
import com.dictionary.common.result.ResultCode;
import com.dictionary.domain.model.User;
import com.dictionary.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户领域服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserDomainService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 注册用户
     */
    public User register(String username, String password, String nickname) {
        if (userRepository.existsByUsername(username)) {
            throw new BusinessException(ResultCode.USERNAME_EXIST);
        }
        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .nickname(nickname)
                .status(1)
                .deleted(0)
                .build();
        return userRepository.save(user);
    }

    /**
     * 验证用户登录
     */
    public User authenticate(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_FOUND));

        if (!user.isEnabled()) {
            throw new BusinessException(ResultCode.FORBIDDEN, "用户已被禁用");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }

        return user;
    }
}
