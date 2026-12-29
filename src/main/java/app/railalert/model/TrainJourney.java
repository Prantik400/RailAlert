package app.railalert.model;

import java.time.LocalDateTime;
import java.util.List;

public class TrainJourney {
	private final String trainNumber;
	private final String trainName;
	private final String sourceCode;
	private final String destinationCode;
	private final LocalDateTime departureAt;
	private final LocalDateTime arrivalAt;
	
	private final List<TravelClass> supportedClasses;
	
	public TrainJourney(String trainNumber, String trainName, String sourceCode, String destinationCode, LocalDateTime departureAt, LocalDateTime arrivalAt, List<TravelClass> supportedClasses) {
		this.trainNumber = trainNumber;
		this.trainName = trainName;
		this.sourceCode = sourceCode;
		this.destinationCode = destinationCode;
		this.departureAt = departureAt;
		this.arrivalAt = arrivalAt;
		this.supportedClasses = List.copyOf(supportedClasses);
	}
	public String getTrainNumber() {
		return trainNumber;
	}
	public String getTrainName() {
		return trainName;
	}
	public String getSourceCode() {
		return sourceCode;
	}
	public String getDestinationCode() {
		return destinationCode;
	}
	public LocalDateTime getDepartureAt() {
		return departureAt;
	}
	public LocalDateTime getArrivalAt() {
		return arrivalAt;
	}
	public List<TravelClass> getSupportedClasses() {
	    return supportedClasses;
	}
	
}
