package com.example.bajajchallenge;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class WebhookResponse {
    @JsonProperty("webhookURL")
    private String webhookURL;
    private String accessToken;
}