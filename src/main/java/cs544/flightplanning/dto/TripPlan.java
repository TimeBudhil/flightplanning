package cs544.flightplanning.dto;

import java.util.List;

public record TripPlan(
    String destination,
    String summary,
    int durationDays,
    BudgetEstimate budget,
    List<DayPlan> itinerary,
    List<String> packingList
) {
    
}
