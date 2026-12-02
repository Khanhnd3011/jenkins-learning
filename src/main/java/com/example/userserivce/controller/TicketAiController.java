package com.example.userserivce.controller;

import com.example.userserivce.dto.ApiResponse;
import com.example.userserivce.dto.TicketClassification;
import com.example.userserivce.service.AiService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class TicketAiController {

    AiService aiService;

    @PostMapping("/classify")
    public ApiResponse<TicketClassification> classify(@RequestBody String message){
        return ApiResponse.success(aiService.classify(message));
    }
}
