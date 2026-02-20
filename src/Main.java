import model.*;
import exceptions.*;

public class Main {

    public static void main(String[] args) {

        Concierto concierto = new Concierto("Rock Fest", true, 1, 100);
        Usuario usuario = new Usuario("Carlos");

        // 1️⃣ CeroEntradasException
        try {
            concierto.calcularPrecioMedio();
        } catch (CeroEntradasExceptions e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }

        // 2️⃣ ConciertoInactivoException
        Concierto inactivo = new Concierto("Pop Fest", false, 10, 80);
        try {
            usuario.comprarEntrada(inactivo, Entradas.Tipo.GRADA);
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }

        // 3️⃣ Compra correcta
        try {
            usuario.comprarEntrada(concierto, Entradas.Tipo.VIP);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // 4️⃣ ConciertoYaAsistidoException
        try {
            usuario.comprarEntrada(concierto, Entradas.Tipo.GRADA);
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }

        // 5️⃣ AforoCompletoException
        Usuario usuario2 = new Usuario("Ana");
        try {
            usuario2.comprarEntrada(concierto, Entradas.Tipo.GRADA);
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }

        // 6️⃣ ConciertoNoAsistidoException
        Concierto otro = new Concierto("Jazz Fest", true, 5, 50);
        try {
            usuario.valorar(otro, 8);
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }

        // 7️⃣ ValoracionIncorrectaException
        try {
            usuario.valorar(concierto, 15);
        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }
    }
}