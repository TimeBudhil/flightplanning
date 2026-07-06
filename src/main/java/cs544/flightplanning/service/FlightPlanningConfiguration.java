package cs544.flightplanning.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlightPlanningConfiguration {

    @Bean
    @Qualifier("openai")
    public ChatClient openAiChatClient(OpenAiChatModel model){
        return ChatClient.builder(model)
            .defaultOptions(OpenAiChatOptions.builder()
                    // .temperature(0.3)
                    .model("gpt-4o")
                    .maxCompletionTokens(2500))
            .build();
    }
    
}
