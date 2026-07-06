package cs544.flightplanning.dto;

public record Activity(
    String name,
    String description,
    String timeOfDay,
    boolean mustSee
) {
    
}
