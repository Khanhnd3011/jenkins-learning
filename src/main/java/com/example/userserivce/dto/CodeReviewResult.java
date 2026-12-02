package com.example.userserivce.dto;

import com.example.userserivce.util.Severity;

public record CodeReviewResult(
        boolean hasIssue,
        Severity severity,
        String issue,
        String explanation,
        String recommendation

) {
}
