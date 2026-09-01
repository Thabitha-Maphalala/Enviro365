package com.enviro365.backend.service;

import com.enviro365.backend.dto.ChatbotResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatbotService {

    private static final String AGENT_NAME = "Mr Penny";

    public ChatbotResponse generateApprovalMessage(String investorName, Double amount, Double interest) {
        String message = String.format(
            "Hello %s! 👋 I'm %s, your financial assistant. Good news! 🎉 Your withdrawal request has been successfully processed. " +
            "You'll receive R%.2f, and with the %.1f%% interest rate over your chosen period, you can expect to earn approximately R%.2f. " +
            "This is a great step towards your financial goals! 💰",
            investorName, AGENT_NAME, amount, 7.4, interest
        );

        return new ChatbotResponse(AGENT_NAME, message, true, "Withdrawal approved and processed successfully");
    }

    public ChatbotResponse generateRejectionMessage(String reason) {
        String message = String.format(
            "Hello! I'm %s, your financial assistant. 😟 Unfortunately, we couldn't process your withdrawal request. Here's why: %s " +
            "We understand this might be disappointing, but these guidelines are in place to protect your financial well-being. " +
            "If you have questions, please contact our support team. 📞",
            AGENT_NAME, reason
        );

        return new ChatbotResponse(AGENT_NAME, message, false, reason);
    }

    public ChatbotResponse generateProfileCreatedMessage(String investorName) {
        String message = String.format(
            "Welcome to Enviro365, %s! 🌍 I'm %s, your financial companion. Your profile has been successfully created! " +
            "We're excited to help you grow your wealth and achieve your investment goals. " +
            "Start exploring your portfolio and make informed financial decisions today! 💼",
            investorName, AGENT_NAME
        );

        return new ChatbotResponse(AGENT_NAME, message, true, "Profile created successfully");
    }

    public ChatbotResponse generateGeneralMessage(String message) {
        return new ChatbotResponse(AGENT_NAME, message, true, "Message delivered by Mr Penny");
    }
}
