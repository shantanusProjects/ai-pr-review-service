package com.shantanu.reviewservice.components;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.shantanu.reviewservice.controller.GitHubWebhookController;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class WebhookSignatureVerifier {
    private final String secret;

    private static final Logger logger = LoggerFactory.getLogger(GitHubWebhookController.class);

    public WebhookSignatureVerifier(@Value("${github.webhook.secret:}") String secret) {
        this.secret = secret;
    }

    public boolean isValid(String payload, String signatureHeader){
        if(secret.isBlank() || null == signatureHeader)
            return false;
        try{
            String algorithm = "HmacSHA256";
            Mac mac = Mac.getInstance(algorithm);
            // Initialize the Mac with the secret key in UTF-8 bytes
            SecretKeySpec secretKeySpec = new SecretKeySpec(
                    secret.getBytes(StandardCharsets.UTF_8),
                    algorithm);
            mac.init(secretKeySpec);
            // Compute the raw HMAC bytes from the payload
            byte[] rawHmac = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            // Convert to lowercase hex string (Java 17+)
            String hexHash = HexFormat.of().formatHex(rawHmac);
            String signature = "sha256=" + hexHash;
            return MessageDigest.isEqual(signature.getBytes(StandardCharsets.UTF_8),signatureHeader.getBytes(StandardCharsets.UTF_8));

        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            logger.error("Error :",e);
            throw new IllegalStateException("Failed to compute HMAC-SHA256", e);
        }
    }
}
