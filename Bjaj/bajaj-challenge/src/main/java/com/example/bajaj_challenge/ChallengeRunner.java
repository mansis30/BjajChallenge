package com.example.bajajchallenge;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ChallengeRunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(ChallengeRunner.class);
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void run(String... args) throws Exception {
        logger.info("Starting the Bajaj Finserv Health Challenge...");

        // Step 1 & 2: Generate the Webhook and get details
        WebhookResponse webhookDetails = generateWebhook();

        if (webhookDetails == null || webhookDetails.getAccessToken() == null) {
            logger.error("Failed to retrieve webhook details. Halting execution.");
            return;
        }

        logger.info("Successfully received webhook URL and token.");

        // Step 3: Determine and solve the SQL problem
        String finalQuery = solveSqlProblem("REG12347"); // Using the example regNo

        // Step 4: Submit the solution
        submitSolution(webhookDetails.getWebhookURL(), webhookDetails.getAccessToken(), finalQuery);
    }

    private WebhookResponse generateWebhook() {
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA"; //

        // Create the request body
        WebhookRequest requestBody = new WebhookRequest("John Doe", "REG12347", "john@example.com"); //

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<WebhookRequest> requestEntity = new HttpEntity<>(requestBody, headers);

        try {
            logger.info("Sending POST request to generate webhook...");
            ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(url, requestEntity, WebhookResponse.class);
            logger.info("Received response: {}", response.getBody());
            return response.getBody();
        } catch (Exception e) {
            logger.error("Error during webhook generation: ", e);
            return null;
        }
    }

    private String solveSqlProblem(String regNo) {
        // Extract the last two digits from the registration number
        String lastTwoDigitsStr = regNo.substring(regNo.length() - 2);
        int number = Integer.parseInt