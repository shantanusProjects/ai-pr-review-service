package com.shantanu.reviewservice.components;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebhookSignatureVerifierTest {

    @Test
    void acceptsValidSignature() {
        WebhookSignatureVerifier verifier =
                new WebhookSignatureVerifier("It's a Secret to Everybody");

        assertTrue(verifier.isValid(
                "Hello, World!",
                "sha256=757107ea0eb2509fc211221cce984b8a37570b6d7586c22c46f4379c8b043e17"));
    }

    @Test
    void rejectsMismatchedSignature() {
        WebhookSignatureVerifier verifier =
                new WebhookSignatureVerifier("It's a Secret to Everybody");

        assertFalse(verifier.isValid("Hello, World!", "sha256=invalid"));
    }

    @Test
    void rejectsPayloadChangedByOneCharacter() {
        WebhookSignatureVerifier verifier =
                new WebhookSignatureVerifier("It's a Secret to Everybody");

        assertFalse(verifier.isValid(
                "Hello, World?",
                "sha256=757107ea0eb2509fc211221cce984b8a37570b6d7586c22c46f4379c8b043e17"));
    }

    @Test
    void rejectsNullSignatureHeader() {
        WebhookSignatureVerifier verifier =
                new WebhookSignatureVerifier("It's a Secret to Everybody");

        assertFalse(verifier.isValid("Hello, World!", null));
    }

    @Test
    void rejectsBlankSecret() {
        WebhookSignatureVerifier verifier = new WebhookSignatureVerifier("");

        assertFalse(verifier.isValid(
                "Hello, World!",
                "sha256=757107ea0eb2509fc211221cce984b8a37570b6d7586c22c46f4379c8b043e17"));
    }
}
