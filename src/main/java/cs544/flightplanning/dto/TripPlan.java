package cs544.flightplanning.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record TripPlan(
    @JsonProperty(required = true)
    String destination,

    @JsonProperty(required = true)
    @JsonPropertyDescription("~50-~250 word summary appealing to the style, highlighting the most important activites")
    String summary,

    @JsonProperty(required = true)
    int durationDays,

    @JsonProperty(required = true)
    @JsonPropertyDescription("matches the estimated sum of all activity")
    BudgetEstimate budget,

    @JsonProperty(required = true)
    List<DayPlan> itinerary,

    @JsonProperty(required = true)
    List<String> packingList
) {
    
}
