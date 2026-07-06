package cs544.flightplanning.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record DayPlan(
    @JsonProperty(required = true)
    int day,
    @JsonProperty(required = true)
    @JsonPropertyDescription("Theme varied around the trip style. Each day may be more or less varied")
    String theme,
    @JsonProperty(required = true)
    List<Activity> activities
) {
    
}
