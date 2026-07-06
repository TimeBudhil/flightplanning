package cs544.flightplanning.dto;

public record BudgetEstimate(
    String currency,
    int accommodation,
    int food,
    int transport,
    int activities
) {
    
}
