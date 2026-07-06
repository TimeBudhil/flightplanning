package cs544.flightplanning.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record BudgetEstimate(
    @JsonProperty(required = true)
    @JsonPropertyDescription("currency type as String")
    String currency,
    
    @JsonProperty(required = true)
    int accommodation,
    @JsonProperty(required = true)
    int food,
    @JsonProperty(required = true)
    int transport,
    @JsonProperty(required = true)
    int activities
) {
    
}
