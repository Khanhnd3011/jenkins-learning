package com.example.userserivce.controller;

import com.example.userserivce.dto.ApiResponse;
import com.example.userserivce.dto.CodeReviewResult;
import com.example.userserivce.dto.request.ChatRequest;
import com.example.userserivce.service.AiService;
import lombok.RequiredArgsConstructor;

import org.springframework.ai.chat.client.ChatClient;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor

public class AIController {


    private final AiService aiService;

    @PostMapping("/test")
    String chat(@RequestBody ChatRequest request){
        return aiService.explain(request.topic(),request.level());
    }

    @PostMapping("/review")
    ApiResponse<CodeReviewResult> review(@RequestBody String code){
        return ApiResponse.success(aiService.review(code));
    }

    @PostMapping("/{conversationId}/messages")
    ApiResponse<String> conversation(@PathVariable String conversationId,
                                     @RequestBody String message){
        return ApiResponse.success(aiService.chat(conversationId,message));
    }


}
