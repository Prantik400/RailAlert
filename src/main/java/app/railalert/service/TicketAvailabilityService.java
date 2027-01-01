package app.railalert.service;

import java.time.ZoneId;
import java.util.Locale;
import app.railalert.exception.InvalidTicketAvailabilityException;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.stereotype.Service;

import app.railalert.dto.TicketAvailabilityResponse;
import app.railalert.model.AvailabilityStatus;
import app.railalert.model.BookingQuota;
import app.railalert.model.TicketAvailability;
import app.railalert.model.TravelClass;
import app.railalert.provider.RailwayDataProvider;

@Service
public class TicketAvailabilityService {

    private final RailwayDataProvider railwayDataProvider;

    public TicketAvailabilityService(
            RailwayDataProvider railwayDataProvider) {
        this.railwayDataProvider = railwayDataProvider;
    }
    
    
    public TicketAvailabilityResponse getTicketAvailability(
    		String trainNumber,
    		String sourceCode,
    		String destinationCode,
    		LocalDate journeyDate,
    		TravelClass travelClass,
    		BookingQuota quota) {
    	
    	validateAvailabilityRequest(
                trainNumber,
                sourceCode,
                destinationCode,
                journeyDate,
                travelClass,
                quota
        );

        trainNumber = trainNumber.strip();
        sourceCode = sourceCode.strip().toUpperCase(Locale.ROOT);
        destinationCode = destinationCode.strip().toUpperCase(Locale.ROOT);
    	
    	Optional<TicketAvailability> result =
    	        railwayDataProvider.getTicketAvailability(
    	            trainNumber,
    	            sourceCode,
    	            destinationCode,
    	            journeyDate,
    	            travelClass,
    	            quota
    	        );
    	
    	TicketAvailability availability;

    	if (result.isPresent()) {
    	    availability = result.get();
    	} 
    	
    	else {
    	    availability = new TicketAvailability(
    	            trainNumber,
    	            sourceCode,
    	            destinationCode,
    	            journeyDate,
    	            travelClass,
    	            quota,
    	            AvailabilityStatus.UNKNOWN,
    	            null
    	    );
    	}

    	return new TicketAvailabilityResponse(
    	        railwayDataProvider.getDataSourceType(),
    	        availability
    	);
    }
    
    
    private void validateAvailabilityRequest(
            String trainNumber,
            String sourceCode,
            String destinationCode,
            LocalDate journeyDate,
            TravelClass travelClass,
            BookingQuota quota) {

        if (trainNumber == null || trainNumber.isBlank()) {
            throw new InvalidTicketAvailabilityException(
                    "Train number is required.");
        }
        if (!trainNumber.strip().matches("[0-9]{5}")) {
            throw new InvalidTicketAvailabilityException(
                    "Train number must contain exactly five digits.");
        }
        if(sourceCode == null || sourceCode.isBlank()) {
        	throw new InvalidTicketAvailabilityException(
        			"Source station is required.");
        }
        if(destinationCode == null || destinationCode.isBlank()) {
        	throw new InvalidTicketAvailabilityException(
        			"Destination station is required.");
        }
        if(sourceCode.strip().equalsIgnoreCase(destinationCode.strip())) {
        	throw new InvalidTicketAvailabilityException(
        			"Source and destination stations cannot be the same.");
        }
        if(journeyDate == null) {
        	throw new InvalidTicketAvailabilityException(
        			"Journey date is required.");
        }
        if(journeyDate.isBefore(LocalDate.now(ZoneId.of("Asia/Kolkata")))) {
        	throw new InvalidTicketAvailabilityException(
        			"Journey date cannot be in the past.");
        }
        if(travelClass == null) {
        	throw new InvalidTicketAvailabilityException(
        			"Travel class is required.");
        }
        if(quota == null) {
        	throw new InvalidTicketAvailabilityException(
        			"Booking quota is required.");
        }
    }
}