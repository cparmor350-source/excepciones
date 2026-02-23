package test;

import model.*;
import exceptions.*;

class tests {

    public static void main(String[] args) {

        testEntrada();
        testConcierto();
        testUsuario();

        System.out.println("Todos los tests ejecutados bien");
    }


    public static void testEntrada() {

        Concierto concierto = new Concierto("Rock", true, 100);

        Entradas grada = new Entradas(concierto, TipoEntrada.GRADA, 50);
        if (grada.getPrecioTotal() != 50) {
            System.out.println("Error en precio GRADA");
        }

        Entradas vip = new Entradas(concierto, TipoEntrada.VIP, 50);
        if (vip.getPrecioTotal() != 75) {
            System.out.println("Error en precio VIP");
        }

        System.out.println("Test Entrada OK");
    }

    public static void testConcierto() {

        Concierto concierto = new Concierto("Pop", true, 100);

        concierto.venderEntrada(50);
        concierto.venderEntrada(70);

        try {
            double media = concierto.calcularPrecioMedio();

            if (media != 60) {
                System.out.println("Error en precio medio");
            }

        } catch (Exception e) {
            System.out.println("No debería lanzar excepción aquí");
        }

        Concierto vacio = new Concierto("Vacío", true, 100);

        try {
            vacio.calcularPrecioMedio();
            System.out.println("Error: debería lanzar CeroEntradasException");
        } catch (CeroEntradasExceptions e) {
            System.out.println("Excepción correcta lanzada");
        }

        System.out.println("Test Concierto bien");
    }


    public static void testUsuario() {

        Concierto concierto = new Concierto("Jazz", true, 100);
        Usuario usuario = new Usuario("Carlos");

        usuario.comprarEntrada(concierto);

        try {
            usuario.valorar(concierto, 8);

            if (!usuario.getValoraciones()) {
                System.out.println("maal,no se guardó la valoración");
            }

          {
                System.out.println("maaal,valoración incorrecta");
            }

        } catch (Exception e) {
            System.out.println("No debería lanzar excepción aquí");
        }

        Usuario usuario2 = new Usuario("Ana");

        try {
            usuario2.valorar(concierto, 7);
            System.out.println("Error, debería decir ConciertoNoAsistidoException");
        } catch (ConciertoNoAsistidoExceptions e) {
            System.out.println("Excepción correctaa ");
        } catch (ValoracionIncorrectaExceptions e) {
            throw new RuntimeException(e);
        }

        System.out.println("Test Usuario bien echo jeje");
    }
}