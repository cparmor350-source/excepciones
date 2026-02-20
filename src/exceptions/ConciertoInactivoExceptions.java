package exceptions;

public class ConciertoInactivoExceptions extends Exception {

    public ConciertoInactivoException() {
        super("El concierto no está activo.");
    }

    public ConciertoInactivoException(String message) {
        super(message);
    }
}