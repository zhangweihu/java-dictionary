package com.dictionary.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 字典词条领域实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Word {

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
    private Integer deleted;

    public boolean isEnabled() {
        return status != null && status == 1;
    }
}
