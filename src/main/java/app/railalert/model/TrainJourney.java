package app.railalert.model;

import java.time.LocalDateTime;

public class TrainJourney {
	private final String trainNumber;
	private final String trainName;
	private final String sourceCode;
	private final String destinationCode;
	private final LocalDateTime departureAt;
	private final LocalDateTime arrivalAt;
	public TrainJourney(String trainNumber, String trainName, String sourceCode, String destinationCode, LocalDateTime departureAt, LocalDateTime arrivalAt) {
		this.trainNumber = trainNumber;
		this.trainName = trainName;
		this.sourceCode = sourceCode;
		this.destinationCode = destinationCode;
		this.departureAt = departureAt;
		this.arrivalAt = arrivalAt;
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
	
}
