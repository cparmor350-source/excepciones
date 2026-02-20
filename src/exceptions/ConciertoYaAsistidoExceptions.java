package exceptions;

public class ConciertoYaAsistidoExceptions extends Exception {

    public ConciertoYaAsistidoExceptions() {
        super("El usuario ya ha asistido a este concierto.");
    }

    public ConciertoYaAsistidoExceptions(String message) {
        super(message);
    }
}