package exceptions;

public class ValoracionIncorrectaExceptions extends Exception {

    public ValoracionIncorrectaExceptions() {
        super("La valoración debe estar entre 0 y 10.");
    }

    public ValoracionIncorrectaExceptions(String message) {
        super(message);
    }
}