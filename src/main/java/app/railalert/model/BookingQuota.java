package app.railalert.model;

public enum BookingQuota {
	GENERAL("GN"),
	TATKAL("TQ"),
	PREMIUM_TATKAL("PT"),
	LADIES("LD"),
	LOWER_BERTH_SENIOR_CITIZEN("SS"),
	PERSON_WITH_DISABILITY("HP"),
	FOREIGN_TOURIST("FT"),
	DUTY_PASS("DP");
	
	private final String code;

	private BookingQuota(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
	}
}
