package exceptions;

public class ConciertoInactivoExceptions extends Exception {

    public ConciertoInactivoExceptions() {
        super("El concierto no está activo.");
    }

    public ConciertoInactivoExceptions(String message) {
        super(message);
    }
}