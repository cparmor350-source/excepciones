package exceptions;

public class AforoCompletoExceptions extends Exception {

    public AforoCompletoExceptions() {
        super("No quedan entradas disponibles (aforo completo).");
    }

    public AforoCompletoExceptions (String message) {
        super(message);
    }
}