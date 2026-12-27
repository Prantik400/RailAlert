package app.railalert.exception;

public class InvalidTrainSearchException extends RuntimeException{
	public InvalidTrainSearchException(String message) {
		super(message);
	}
}
