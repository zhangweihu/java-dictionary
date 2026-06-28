package com.dictionary.application.service;

import com.dictionary.domain.model.Word;
import com.dictionary.domain.service.WordDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 词条应用服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WordAppService {

    private final WordDomainService wordDomainService;

    public Word createWord(Word word) {
        log.info("创建词条: {}", word.getWord());
        return wordDomainService.createWord(word);
    }

    public Word updateWord(Long id, Word word) {
        log.info("更新词条: id={}", id);
        return wordDomainService.updateWord(id, word);
    }

    public void deleteWord(Long id) {
        log.info("删除词条: id={}", id);
        wordDomainService.deleteWord(id);
    }

    public Word getWordById(Long id) {
        return wordDomainService.getById(id);
    }

    public List<Word> searchWords(String keyword) {
        log.info("搜索词条: keyword={}", keyword);
        return wordDomainService.searchByKeyword(keyword);
    }
}
