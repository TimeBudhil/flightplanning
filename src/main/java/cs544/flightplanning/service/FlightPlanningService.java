package cs544.flightplanning.service;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import cs544.flightplanning.dto.TripPlan;

@Service
public class FlightPlanningService {

    @Autowired
    @Qualifier("openai")
    private ChatClient openaiChatClient;

    private final SystemPromptTemplate systemTemplate = 
        new SystemPromptTemplate(new ClassPathResource("prompts/system_flightplanning.st"));
    
    private final PromptTemplate userTemplate =
        new PromptTemplate(new ClassPathResource("prompts/user_prompttemplate.st"));

    public TripPlan planFlightGivenPrompt(String destination, String days, String style){
        //destination
        //days
        //style
        Message systemMessage = systemTemplate.createMessage();

        Message userMessage = userTemplate.createMessage(Map.of(
                "destination", destination,
                "days", days,
                "style", style
        ));

        // Prompt prompt = new Prompt(List.of(systemMessage,userMessage));
        TripPlan plan = openaiChatClient.prompt()
            .system(systemMessage.getText())
            .user(userMessage.getText())
            .call()
            .entity(TripPlan.class);

            // ✅ prompt().system().user().entity() works.
            // ❌ prompt(existingPrompt).entity() fails with an empty conversion.
        System.out.println(plan);
        return plan;
    }
    
    
}
