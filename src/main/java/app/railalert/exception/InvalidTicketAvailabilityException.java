package app.railalert.exception;

public class InvalidTicketAvailabilityException extends RuntimeException{
	public InvalidTicketAvailabilityException(String message) {
		super(message);
	}
}
