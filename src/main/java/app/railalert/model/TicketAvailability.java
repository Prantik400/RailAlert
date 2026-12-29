package app.railalert.model;

import java.time.LocalDate;

public class TicketAvailability {
	private final String trainNumber;
	private final String sourceCode;
	private final String destinationCode;
	private final LocalDate journeyDate;
	private final TravelClass travelClass;
	private final BookingQuota quota;
	private final AvailabilityStatus status;
	private final Integer count;
	
	public TicketAvailability(String trainNumber, String sourceCode, String destinationCode, LocalDate journeyDate,
			TravelClass travelClass, BookingQuota quota, AvailabilityStatus status, Integer count) {
		this.trainNumber = trainNumber;
		this.sourceCode = sourceCode;
		this.destinationCode = destinationCode;
		this.journeyDate = journeyDate;
		this.travelClass = travelClass;
		this.quota = quota;
		this.status = status;
		this.count = count;
	}

	public String getTrainNumber() {
		return trainNumber;
	}

	public String getSourceCode() {
		return sourceCode;
	}

	public String getDestinationCode() {
		return destinationCode;
	}

	public LocalDate getJourneyDate() {
		return journeyDate;
	}

	public TravelClass getTravelClass() {
		return travelClass;
	}

	public BookingQuota getQuota() {
		return quota;
	}

	public AvailabilityStatus getStatus() {
		return status;
	}

	public Integer getCount() {
		return count;
	}
}
