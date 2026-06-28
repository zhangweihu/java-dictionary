package com.dictionary.domain.service;

import com.dictionary.common.exception.BusinessException;
import com.dictionary.common.result.ResultCode;
import com.dictionary.domain.model.Word;
import com.dictionary.domain.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 词条领域服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WordDomainService {

    private final WordRepository wordRepository;

    /**
     * 新增词条
     */
    public Word createWord(Word word) {
        if (wordRepository.existsByWord(word.getWord())) {
            throw new BusinessException(ResultCode.WORD_EXIST);
        }
        word.setStatus(1);
        word.setDeleted(0);
        return wordRepository.save(word);
    }

    /**
     * 更新词条
     */
    public Word updateWord(Long id, Word word) {
        Word existing = wordRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.WORD_NOT_FOUND));

        existing.setPronunciation(word.getPronunciation());
        existing.setPartOfSpeech(word.getPartOfSpeech());
        existing.setDefinition(word.getDefinition());
        existing.setExample(word.getExample());
        existing.setSource(word.getSource());
        existing.setTags(word.getTags());

        return wordRepository.save(existing);
    }

    /**
     * 删除词条（逻辑删除）
     */
    public void deleteWord(Long id) {
        if (!wordRepository.findById(id).isPresent()) {
            throw new BusinessException(ResultCode.WORD_NOT_FOUND);
        }
        wordRepository.deleteById(id);
    }

    /**
     * 根据ID查询词条
     */
    public Word getById(Long id) {
        return wordRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.WORD_NOT_FOUND));
    }

    /**
     * 关键词搜索词条
     */
    public List<Word> searchByKeyword(String keyword) {
        return wordRepository.searchByKeyword(keyword);
    }
}
