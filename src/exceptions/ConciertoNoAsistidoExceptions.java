package exceptions;

public class ConciertoNoAsistidoExceptions extends Exception {

    public ConciertoNoAsistidoExceptions() {
        super("No puedes valorar un concierto al que no has asistido.");
    }

    public ConciertoNoAsistidoExceptions(String message) {
        super(message);
    }
}