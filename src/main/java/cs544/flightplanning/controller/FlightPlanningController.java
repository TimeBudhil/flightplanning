package cs544.flightplanning.controller;

import cs544.flightplanning.service.FlightPlanningService;
import org.springframework.web.bind.annotation.RestController;

import cs544.flightplanning.dto.TripPlan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class FlightPlanningController {
    private final FlightPlanningService flightPlanningService;

    FlightPlanningController(FlightPlanningService flightPlanningService) {
        this.flightPlanningService = flightPlanningService;
    }

    @GetMapping("/travel/plan")
    public TripPlan getFlightTripPlan(
        @RequestParam("destination") String destination,
        @RequestParam("days") String days,
        @RequestParam("style") String style) {
        return flightPlanningService.planFlightGivenPrompt(destination, days, style);
    }
    
}
