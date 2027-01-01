package app.railalert.dto;

import app.railalert.model.DataSourceType;
import app.railalert.model.TicketAvailability;

public class TicketAvailabilityResponse {
	private final DataSourceType dataSource;
	private final TicketAvailability availability;
	
	public TicketAvailabilityResponse(DataSourceType dataSource, TicketAvailability availability) {
		this.dataSource = dataSource;
		this.availability = availability;
	}

	public DataSourceType getDataSource() {
		return dataSource;
	}

	public TicketAvailability getAvailability() {
		return availability;
	}
	
	
}
