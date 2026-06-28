package com.dictionary.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dictionary.domain.model.Word;
import com.dictionary.domain.repository.WordRepository;
import com.dictionary.infrastructure.persistence.mapper.WordMapper;
import com.dictionary.infrastructure.persistence.po.WordPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 词条仓储实现
 */
@Repository
@RequiredArgsConstructor
public class WordRepositoryImpl implements WordRepository {

    private final WordMapper wordMapper;

    @Override
    public Optional<Word> findById(Long id) {
        WordPO po = wordMapper.selectById(id);
        return Optional.ofNullable(toDomain(po));
    }

    @Override
    public Optional<Word> findByWord(String word) {
        WordPO po = wordMapper.selectOne(
                new LambdaQueryWrapper<WordPO>().eq(WordPO::getWord, word)
        );
        return Optional.ofNullable(toDomain(po));
    }

    @Override
    public List<Word> searchByKeyword(String keyword) {
        List<WordPO> poList = wordMapper.selectList(
                new LambdaQueryWrapper<WordPO>()
                        .like(WordPO::getWord, keyword)
                        .or()
                        .like(WordPO::getDefinition, keyword)
                        .orderByDesc(WordPO::getCreateTime)
        );
        return poList.stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Word save(Word word) {
        WordPO po = toPO(word);
        if (po.getId() == null) {
            wordMapper.insert(po);
        } else {
            wordMapper.updateById(po);
        }
        return toDomain(po);
    }

    @Override
    public void deleteById(Long id) {
        wordMapper.deleteById(id);
    }

    @Override
    public boolean existsByWord(String word) {
        return wordMapper.exists(new LambdaQueryWrapper<WordPO>().eq(WordPO::getWord, word));
    }

    @Override
    public long count() {
        return wordMapper.selectCount(null);
    }

    // --- PO <-> Domain 转换 ---

    private Word toDomain(WordPO po) {
        if (po == null) return null;
        return Word.builder()
                .id(po.getId())
                .word(po.getWord())
                .pronunciation(po.getPronunciation())
                .partOfSpeech(po.getPartOfSpeech())
                .definition(po.getDefinition())
                .example(po.getExample())
                .source(po.getSource())
                .tags(po.getTags())
                .status(po.getStatus())
                .createTime(po.getCreateTime())
                .updateTime(po.getUpdateTime())
                .deleted(po.getDeleted())
                .build();
    }

    private WordPO toPO(Word word) {
        WordPO po = new WordPO();
        po.setId(word.getId());
        po.setWord(word.getWord());
        po.setPronunciation(word.getPronunciation());
        po.setPartOfSpeech(word.getPartOfSpeech());
        po.setDefinition(word.getDefinition());
        po.setExample(word.getExample());
        po.setSource(word.getSource());
        po.setTags(word.getTags());
        po.setStatus(word.getStatus());
        return po;
    }
}
