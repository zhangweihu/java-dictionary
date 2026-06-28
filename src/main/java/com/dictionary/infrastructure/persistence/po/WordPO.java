package com.dictionary.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 词条持久化对象
 */
@Data
@TableName("dict_word")
public class WordPO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String word;
    private String pronunciation;
    private String partOfSpeech;
    private String definition;
    private String example;
    private String source;
    private String tags;
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;
}
