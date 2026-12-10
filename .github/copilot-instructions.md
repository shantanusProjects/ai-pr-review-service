# Project instructions for Copilot

## Stack
- Java 21, Spring Boot 4.2, Maven
- Package root: com.shantanu.reviewservice
- Layers: controller -> service -> client (external calls)

## Rules
- Use constructor injection, never field injection.
- Use records for DTOs. Validate request bodies with Jakarta Validation.
- Never hardcode API keys. Read them from environment variables.
- Every new service class needs a JUnit 5 + Mockito test.
- Keep LLM prompts in src/main/resources/prompts/, not in Java strings.
- Return consistent JSON error responses via @RestControllerAdvice.
- This project uses Spring Boot 4.2, Spring Framework 7.1 and Jackson 3. Do not use Spring Boot 3 or Jackson 2 imports or APIs.
- Spring AI version is 2.1.x. Verify APIs against the official Spring AI 2.1 docs, not older examples.