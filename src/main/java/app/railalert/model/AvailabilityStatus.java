package app.railalert.model;

public enum AvailabilityStatus {
	AVAILABLE("AVL"),
	RAC("RAC"),
	WAITLIST("WL"),
	GENERAL_WAITING_LIST("GNWL"),
	NOT_AVAILABLE("NOT AVAILABLE"),
	CURRENT_AVAILABLE("CURR AVL"),
	TATKAL_WAITING_LIST("TQWL"),
	REMOTE_LOCATION_WAITING_LIST("RLWL"),
	POOLED_QUOTA_WAITING_LIST("PQWL"),
	TRAIN_DEPARTED("TRAIN DEPARTED"),
	CANCELLED("CANCELLED"),
	REGRET("REGRET"),
	UNKNOWN("UNKNOWN");
	
	private final String status;
	
	private AvailabilityStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return status;
	}
}