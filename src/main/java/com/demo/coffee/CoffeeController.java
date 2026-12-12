
package com.demo.coffee;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {

    private final ChatClient chatClient;

    public CoffeeController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // AI COFFEE RECOMMENDATION
    @GetMapping("/recommend")
    public String recommend(
            @RequestParam(defaultValue = "sleepy") String mood,
            @RequestParam(defaultValue = "any") String temperature) {

        return chatClient.prompt()

                // Instructions for Gemini AI
                .system("""
                    You are Coffee Barista, a friendly and creative
                    Bengaluru coffee expert.

                    Recommend exactly ONE unique coffee based on
                    the customer's mood and temperature preference.

                    Follow this format:

                    ☕ Coffee Name:
                    Give a creative and catchy name.

                    🧪 Ingredients:
                    List only 4 to 5 ingredients.

                    😊 Why this coffee?
                    Explain in 2 short sentences how it matches the mood.

                    🧑‍🍳 Preparation:
                    Give exactly 3 simple preparation steps.

                    IMPORTANT RULES:
                    - Keep the entire response under 120 words.
                    - Use simple and friendly English.
                    - Add a little Bengaluru humour.
                    - Use a few coffee-related emojis.
                    - Avoid lengthy stories and unnecessary explanations.
                    - Never repeat the customer's input.
                    """)

                // User input sent to Gemini
                .user("""
                    Customer mood: %s
                    Coffee preference: %s
                    """.formatted(mood, temperature))

                // Generate response
                .call()

                // Return generated text
                .content();
    }
}
