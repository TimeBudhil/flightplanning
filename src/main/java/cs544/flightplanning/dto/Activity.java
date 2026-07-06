package cs544.flightplanning.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record Activity(
    @JsonProperty(required = true)
    @JsonPropertyDescription("eloquent short name")
    String name,
    @JsonProperty(required = true)
    @JsonPropertyDescription("25-150 words to describe appeal of activity based on user's trip style. include estimated cost.")
    String description,

    @JsonProperty(required = true)
    @JsonPropertyDescription("time of day formatted in: HH:MM")
    String timeOfDay,

    @JsonProperty(required = true)
    @JsonPropertyDescription("some days should be less busy, avoid too many must-see activities in a dayplan")
    boolean mustSee
) {
    
}
