package com.dictionary.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dictionary.infrastructure.persistence.po.WordPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 词条 Mapper
 */
@Mapper
public interface WordMapper extends BaseMapper<WordPO> {
}
