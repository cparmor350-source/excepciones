package model;

import exceptions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Usuario {

    private String nombre;
    private List<Concierto> conciertosAsistidos;
    private Map<Concierto, Integer> valoraciones;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.conciertosAsistidos = new ArrayList<>();
        this.valoraciones = new HashMap<>();
    }

    public void comprarEntrada(Concierto concierto, Entradas.Tipo tipo)
            throws ConciertoInactivoExceptions,
            ConciertoYaAsistidoExceptions,
            AforoCompletoExceptions {

        if (!concierto.isActivo()) {
            throw new ConciertoInactivoExceptions();
        }

        if (conciertosAsistidos.contains(concierto)) {
            throw new ConciertoYaAsistidoExceptions();
        }

        if (!concierto.hayAforoDisponible()) {
            throw new AforoCompletoExceptions();
        }

        Entradas entrada = new Entradas(concierto, tipo);
        concierto.venderEntrada(entrada);
        conciertosAsistidos.add(concierto);
    }

    public void valorar(Concierto concierto, int nota)
            throws ConciertoNoAsistidoExceptions,
            ValoracionIncorrectaExceptions {

        if (!conciertosAsistidos.contains(concierto)) {
            throw new ConciertoNoAsistidoExceptions();
        }

        if (nota < 0 || nota > 10) {
            throw new ValoracionIncorrectaExceptions();
        }

        valoraciones.put(concierto, nota);
    }

    public Map<Concierto, Integer> getValoraciones() {
        return valoraciones;
    }

    public String getNombre() {
        return nombre;
    }
}