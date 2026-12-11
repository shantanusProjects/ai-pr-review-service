package com.shantanu.reviewservice.controller;

import com.shantanu.reviewservice.components.WebhookSignatureVerifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/webhooks")
public class GitHubWebhookController {

    private static final Logger logger = LoggerFactory.getLogger(GitHubWebhookController.class);

    private WebhookSignatureVerifier verifier;

    public GitHubWebhookController(WebhookSignatureVerifier verifier) {
        this.verifier = verifier;
    }

    @PostMapping("/github")
    public ResponseEntity<String> receive(
        @RequestHeader("X-GitHub-Event") String event,
        @RequestHeader(value = "X-Hub-Signature-256", required = false) String signature,
        @RequestBody String payload){

            logger.info("The event is :{} and the length of payload is :{}",event,payload.length());
            if(!verifier.isValid(payload,signature))
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("invalid signature");
            return ResponseEntity.ok("received");
    }

}
