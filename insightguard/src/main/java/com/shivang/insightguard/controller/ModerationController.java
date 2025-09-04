package com.shivang.insightguard.controller;

import com.shivang.insightguard.dto.ModerationRequest;
import com.shivang.insightguard.dto.ModerationResponse;
import com.shivang.insightguard.service.ModerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/moderate")
public class ModerationController {

    private final ModerationService moderationService;

    @Autowired
    public ModerationController(ModerationService moderationService) {
        this.moderationService = moderationService;
    }

    @PostMapping("/text-async")
    public ResponseEntity<ModerationResponse> moderateTextAsync(@RequestBody ModerationRequest request) {
        ModerationResponse response = moderationService.queueTextForModeration(request);
        return ResponseEntity.accepted().body(response);
    }
}