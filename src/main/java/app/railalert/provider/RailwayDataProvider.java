package app.railalert.provider;

import java.util.Optional;

import app.railalert.model.TicketAvailability;
import app.railalert.model.TravelClass;
import app.railalert.model.BookingQuota;

import java.time.LocalDate;
import app.railalert.model.DataSourceType;
import java.util.List;
import app.railalert.model.TrainJourney;

public interface RailwayDataProvider {
	abstract List<TrainJourney> searchTrains(
			String sourceCode, 
			String destinationCode, 
			LocalDate journeyDate);
	abstract DataSourceType getDataSourceType();
	abstract Optional<TicketAvailability> getTicketAvailability(
	        String trainNumber,
	        String sourceCode,
	        String destinationCode,
	        LocalDate journeyDate,
	        TravelClass travelClass,
	        BookingQuota quota);
}
