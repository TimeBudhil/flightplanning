package cs544.flightplanning.dto;

import java.util.List;

public record DayPlan(
    int day,
    String theme,
    List<Activity> activities
) {
    
}
