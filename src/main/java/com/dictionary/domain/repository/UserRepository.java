package com.dictionary.domain.repository;

import com.dictionary.domain.model.User;

import java.util.Optional;

/**
 * 用户仓储接口（领域层定义，基础设施层实现）
 */
public interface UserRepository {

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    User save(User user);

    boolean existsByUsername(String username);
}
