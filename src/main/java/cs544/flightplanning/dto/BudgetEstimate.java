package cs544.flightplanning.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BudgetEstimate(
    @JsonProperty(required = true)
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
