package com.enviro365.backend.dto;

public class ChatbotResponse {
    private String agentName;
    private String message;
    private Boolean success;
    private String details;

    public ChatbotResponse() {
    }

    public ChatbotResponse(String agentName, String message, Boolean success, String details) {
        this.agentName = agentName;
        this.message = message;
        this.success = success;
        this.details = details;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
