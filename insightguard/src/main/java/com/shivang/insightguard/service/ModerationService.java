package com.shivang.insightguard.service;

import com.shivang.insightguard.dto.ModerationRequest;
import com.shivang.insightguard.dto.ModerationResponse;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class ModerationService {

    public ModerationResponse queueTextForModeration(ModerationRequest request) {
        // 1. Generate a unique job ID
        String jobId = UUID.randomUUID().toString();
        System.out.println("Queuing job " + jobId + " for content: " + request.getContent());

        // 2. TODO: Add logic to send a message to an AWS SQS queue
        //    The message will contain the jobId and the content.

        // 3. Return the job ID to the client
        ModerationResponse response = new ModerationResponse();
        response.setJobId(jobId);
        response.setStatus("QUEUED");
        return response;
    }
}