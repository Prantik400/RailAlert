package app.railalert.provider;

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
}
