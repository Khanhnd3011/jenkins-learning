package com.example.userserivce.dto;

import com.example.userserivce.util.Priority;
import com.example.userserivce.util.TicketCategory;

public record TicketClassification(
        TicketCategory category,
        Priority priority,
        String summary,
        String reason
) {
}
