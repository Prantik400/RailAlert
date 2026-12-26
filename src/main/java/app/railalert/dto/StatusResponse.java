package app.railalert.dto;

public class StatusResponse {
	private final String application;
	private final String status;
	private final String message;
	public StatusResponse(String application, String status, String message) {
		this.application = application;
		this.status = status;
		this.message = message;
	}
	public String getApplication() {
		return application;
	}
	public String getStatus() {
		return status;
	}
	public String getMessage() {
		return message;
	}
}
