package com.dictionary.interfaces.controller;

import com.dictionary.application.service.WordAppService;
import com.dictionary.common.result.Result;
import com.dictionary.domain.model.Word;
import com.dictionary.interfaces.dto.WordRequest;
import com.dictionary.interfaces.dto.WordResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 词条接口
 */
@Slf4j
@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordController {

    private final WordAppService wordAppService;

    /**
     * 新增词条
     */
    @PostMapping
    public Result<WordResponse> createWord(@Valid @RequestBody WordRequest request) {
        Word word = wordAppService.createWord(request.toDomain());
        return Result.success("创建成功", WordResponse.fromDomain(word));
    }

    /**
     * 更新词条
     */
    @PutMapping("/{id}")
    public Result<WordResponse> updateWord(@PathVariable Long id,
                                           @Valid @RequestBody WordRequest request) {
        Word word = wordAppService.updateWord(id, request.toDomain());
        return Result.success("更新成功", WordResponse.fromDomain(word));
    }

    /**
     * 删除词条
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteWord(@PathVariable Long id) {
        wordAppService.deleteWord(id);
        return Result.success("删除成功", null);
    }

    /**
     * 根据ID查询词条
     */
    @GetMapping("/{id}")
    public Result<WordResponse> getWordById(@PathVariable Long id) {
        Word word = wordAppService.getWordById(id);
        return Result.success(WordResponse.fromDomain(word));
    }

    /**
     * 搜索词条
     */
    @GetMapping("/search")
    public Result<List<WordResponse>> searchWords(@RequestParam String keyword) {
        List<Word> words = wordAppService.searchWords(keyword);
        List<WordResponse> responses = words.stream()
                .map(WordResponse::fromDomain)
                .collect(Collectors.toList());
        return Result.success(responses);
    }
}
