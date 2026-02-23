import exceptions.*;
import model.Concierto;
import model.Usuario;

public class Main {

    public static void main(String[] args) {

        Concierto concierto1 = new Concierto("RockFest", false, 2);
        Concierto concierto2 = new Concierto("PopNight", true, 1);

        Usuario usuario = new Usuario("Carlos");

        //CeroEntradasException
        try {
            concierto1.calcularPrecioMedio();
        } catch (CeroEntradasExceptions e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }

        // ConciertoInactivoException
        try {
            usuario.comprarEntrada(concierto1, 50);
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }

        //Compra válida
        try {
            usuario.comprarEntrada(concierto2, 40);
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }

        // ConciertoYaAsistidoException
        try {
            usuario.comprarEntrada(concierto2, 40);
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }

        // AforoCompletoException
        Usuario usuario2 = new Usuario("Ana");
        try {
            usuario2.comprarEntrada(concierto2, 40);
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }

        // ConciertoNoAsistidoException
        try {
            usuario2.valorar(concierto1, 8);
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }

        // ValoracionIncorrecta
        try {
            usuario.valorar(concierto2, 15);
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }
    }
}