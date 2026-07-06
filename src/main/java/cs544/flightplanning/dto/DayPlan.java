package cs544.flightplanning.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record DayPlan(
    @JsonProperty(required = true)
    @JsonPropertyDescription("matches numebr of days provided by user")
    int day,
    @JsonProperty(required = true)
    @JsonPropertyDescription("Day-theme varied around the trip style. Each day may be more or less varied depending on user preferences")
    String theme,
    @JsonProperty(required = true)
    List<Activity> activities
) {
    
}
