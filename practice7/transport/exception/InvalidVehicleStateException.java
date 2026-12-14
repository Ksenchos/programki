package practice7.transport.exception;

public class InvalidVehicleStateException extends RuntimeException {
    public InvalidVehicleStateException(String message) {
        super(message);
    }
}
