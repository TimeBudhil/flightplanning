package cs544.flightplanning.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record Activity(
    @JsonProperty(required = true)
    @JsonPropertyDescription("Select activity based on style. Include only some activites that are outside of user's style")
    String name,
    @JsonProperty(required = true)
    @JsonPropertyDescription("25-150 words to describe appealing to the trip style. include estimated cost. & total estimated time")
    String description,

    @JsonProperty(required = true)
    @JsonPropertyDescription("time of day formatted in: HH:MM to HH:MM")
    String timeOfDay,

    @JsonProperty(required = true)
    @JsonPropertyDescription("some days should be less busy, avoid too many must-see activities in a dayplan. if not aligning with style, but still highly recommended mustsSe = false")
    boolean mustSee
) {
    
}
