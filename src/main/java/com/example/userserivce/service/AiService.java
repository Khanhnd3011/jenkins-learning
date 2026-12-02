package com.example.userserivce.service;

import com.example.userserivce.dto.CodeReviewResult;
import com.example.userserivce.dto.TicketClassification;

public interface AiService {

    String explain (String topic, String level);

    TicketClassification classify(String message);

    CodeReviewResult review(String code);


    String chat(String conversationId, String message);
}
