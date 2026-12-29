package app.railalert.model;

public enum TravelClass {
	SECOND_SITTING("2S"),
	FIRST_CLASS("FC"),
	AC_CHAIR_CAR("CC"),
	EXECUTIVE_CHAIR_CAR("EC"),
	VISTADOME_AC("EV"),
	SLEEPER("SL"),
	AC_3_TIER_ECONOMY("3E"),
	AC_3_TIER("3A"),
	AC_2_TIER("2A"),
	FIRST_AC("1A");
	
	private final String code;
	
	private TravelClass(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
	}
}
