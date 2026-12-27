package app.railalert.provider;

import java.time.LocalDate;
import java.util.List;
import app.railalert.model.TrainJourney;

public interface RailwayDataProvider {
	abstract List<TrainJourney> searchTrains(
			String sourceCode, 
			String destinationCode, 
			LocalDate journeyDate);
}
