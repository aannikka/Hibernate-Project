package app.exceptions;

public class StudentDAOException extends RuntimeException {
    public StudentDAOException(String message, Throwable cause) {
        super(message, cause);
    }
}