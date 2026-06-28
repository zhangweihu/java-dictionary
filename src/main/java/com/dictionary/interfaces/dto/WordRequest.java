package com.dictionary.interfaces.dto;

import com.dictionary.domain.model.Word;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 词条请求
 */
@Data
public class WordRequest {

    @NotBlank(message = "词条不能为空")
    private String word;

    private String pronunciation;
    private String partOfSpeech;

    @NotBlank(message = "释义不能为空")
    private String definition;

    private String example;
    private String source;
    private String tags;

    /**
     * 转换为领域对象
     */
    public Word toDomain() {
        return Word.builder()
                .word(this.word)
                .pronunciation(this.pronunciation)
                .partOfSpeech(this.partOfSpeech)
                .definition(this.definition)
                .example(this.example)
                .source(this.source)
                .tags(this.tags)
                .build();
    }
}
