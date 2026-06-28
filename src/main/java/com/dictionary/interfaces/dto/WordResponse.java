package com.dictionary.interfaces.dto;

import com.dictionary.domain.model.Word;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 词条响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WordResponse {

    private Long id;
    private String word;
    private String pronunciation;
    private String partOfSpeech;
    private String definition;
    private String example;
    private String source;
    private String tags;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public static WordResponse fromDomain(Word word) {
        return WordResponse.builder()
                .id(word.getId())
                .word(word.getWord())
                .pronunciation(word.getPronunciation())
                .partOfSpeech(word.getPartOfSpeech())
                .definition(word.getDefinition())
                .example(word.getExample())
                .source(word.getSource())
                .tags(word.getTags())
                .status(word.getStatus())
                .createTime(word.getCreateTime())
                .updateTime(word.getUpdateTime())
                .build();
    }
}
