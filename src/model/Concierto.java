package model;

import exceptions.CeroEntradasExceptions;

import java.util.ArrayList;
import java.util.List;

public class Concierto {

    private String nombre;
    private boolean activo;
    private int aforoMaximo;
    private double precioBase;
    private List<Entradas> entradasVendidas;

    public Concierto(String nombre, boolean activo, int aforoMaximo, double precioBase) {
        this.nombre = nombre;
        this.activo = activo;
        this.aforoMaximo = aforoMaximo;
        this.precioBase = precioBase;
        this.entradasVendidas = new ArrayList<>();
    }

    public double calcularPrecioMedio() throws CeroEntradasExceptions {

        if (entradasVendidas.isEmpty()) {
            throw new CeroEntradasExceptions();
        }

        double total = 0;

        for (Entradas e : entradasVendidas) {
            total += e.getPrecioTotal();
        }

        return total / entradasVendidas.size();
    }

    public void venderEntrada(Entradas entrada) {
        entradasVendidas.add(entrada);
    }

    public boolean isActivo() {
        return activo;
    }

    public boolean hayAforoDisponible() {
        return entradasVendidas.size() < aforoMaximo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public String getNombre() {
        return nombre;
    }
}