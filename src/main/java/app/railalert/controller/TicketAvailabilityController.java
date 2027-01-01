package app.railalert.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import app.railalert.dto.TicketAvailabilityResponse;
import app.railalert.model.BookingQuota;
import app.railalert.model.TravelClass;
import app.railalert.service.TicketAvailabilityService;

@RestController
@RequestMapping("/api/v1/availability")
public class TicketAvailabilityController {

    private final TicketAvailabilityService ticketAvailabilityService;

    public TicketAvailabilityController(TicketAvailabilityService ticketAvailabilityService) {
		this.ticketAvailabilityService = ticketAvailabilityService;
	}

	@GetMapping
    public TicketAvailabilityResponse getTicketAvailability(
            @RequestParam("trainNumber") String trainNumber,
            @RequestParam("source") String sourceCode,
            @RequestParam("destination") String destinationCode,
            @RequestParam("date")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate journeyDate,
            @RequestParam("travelClass") TravelClass travelClass,
            @RequestParam("quota") BookingQuota quota) {

		return ticketAvailabilityService.getTicketAvailability(
				trainNumber, 
				sourceCode, 
				destinationCode, 
				journeyDate, 
				travelClass, 
				quota);
    }
}