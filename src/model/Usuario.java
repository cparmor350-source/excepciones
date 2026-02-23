package model;

import exceptions.*;

import java.util.HashSet;
import java.util.Set;

public class Usuario {

    private String nombre;
    private Set<Concierto> conciertosAsistidos;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.conciertosAsistidos = new HashSet<>();
    }

    public void comprarEntrada(Concierto concierto, double precio)
            throws ConciertoInactivoExceptions,
            ConciertoYaAsistidoExceptions,
            AforoCompletoExceptions {

        if (!concierto.isActivo()) {
            throw new ConciertoInactivoExceptions("El concierto no está activo.");
        }

        if (conciertosAsistidos.contains(concierto)) {
            throw new ConciertoYaAsistidoExceptions("Ya has asistido a este concierto.");
        }

        if (concierto.getEntradasVendidas() >= concierto.getAforoMaximo()) {
            throw new AforoCompletoExceptions("No hay entradas disponibles. Aforo completo.");
        }

        concierto.venderEntrada(precio);
        conciertosAsistidos.add(concierto);
    }

    public void valorar(Concierto concierto, int valoracion)
            throws ConciertoNoAsistidoExceptions,
            ValoracionIncorrectaExceptions {

        if (!conciertosAsistidos.contains(concierto)) {
            throw new ConciertoNoAsistidoExceptions("No puedes valorar un concierto al que no has asistido.");
        }

        if (valoracion < 0 || valoracion > 10) {
            throw new ValoracionIncorrectaExceptions("La valoración debe estar entre 0 y 10.");
        }

        System.out.println("Valoración registrada: " + valoracion);
    }

    public void comprarEntrada(Concierto concierto) {
    }

    public boolean getValoraciones() {

        return false;
    }
}
