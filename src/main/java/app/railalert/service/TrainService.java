package app.railalert.service;


import java.time.LocalDate;
import java.util.List;

import java.time.ZoneId;

import org.springframework.stereotype.Service;

import app.railalert.dto.TrainSearchResponse;
import app.railalert.exception.InvalidTrainSearchException;
import app.railalert.model.DataSourceType;
import app.railalert.model.TrainJourney;
import app.railalert.provider.RailwayDataProvider;

@Service
public class TrainService {

    private final RailwayDataProvider railwayDataProvider;

    public TrainService(RailwayDataProvider railwayDataProvider) {
        this.railwayDataProvider = railwayDataProvider;
    }

    public TrainSearchResponse searchTrains(
            String sourceCode,
            String destinationCode,
            LocalDate journeyDate) {
    	
    	validateSearch(sourceCode, destinationCode, journeyDate);

    	List<TrainJourney> trains = railwayDataProvider.searchTrains(
    	        sourceCode.strip(),
    	        destinationCode.strip(),
    	        journeyDate);

        DataSourceType dataSource =
                railwayDataProvider.getDataSourceType();

        return new TrainSearchResponse(dataSource, trains);
    }
    private void validateSearch(
            String sourceCode,
            String destinationCode,
            LocalDate journeyDate) {

        if (sourceCode == null || sourceCode.isBlank()) {
            throw new InvalidTrainSearchException(
                    "Source station is required.");
        }

        if (destinationCode == null || destinationCode.isBlank()) {
            throw new InvalidTrainSearchException(
                    "Destination station is required.");
        }

        if (sourceCode.strip().equalsIgnoreCase(destinationCode.strip())) {
            throw new InvalidTrainSearchException(
                    "Source and destination stations cannot be the same.");
        }

        if (journeyDate == null) {
            throw new InvalidTrainSearchException(
                    "Journey date is required.");
        }

        if (journeyDate.isBefore(
                LocalDate.now(ZoneId.of("Asia/Kolkata")))) {

            throw new InvalidTrainSearchException(
                    "Journey date cannot be in the past.");
        }
    }
    
}