package com.dictionary.domain.repository;

import com.dictionary.domain.model.Word;

import java.util.List;
import java.util.Optional;

/**
 * 词条仓储接口（领域层定义，基础设施层实现）
 */
public interface WordRepository {

    Optional<Word> findById(Long id);

    Optional<Word> findByWord(String word);

    List<Word> searchByKeyword(String keyword);

    Word save(Word word);

    void deleteById(Long id);

    boolean existsByWord(String word);

    long count();
}
