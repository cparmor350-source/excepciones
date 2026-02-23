package model;

import exceptions.CeroEntradasExceptions;

public class Concierto {

    private String nombre;
    private boolean activo;
    private int aforoMaximo;
    private int entradasVendidas;
    private double sumaPrecios;

    public Concierto(String nombre, boolean activo, int aforoMaximo) {
        this.nombre = nombre;
        this.activo = activo;
        this.aforoMaximo = aforoMaximo;
        this.entradasVendidas = 0;
        this.sumaPrecios = 0;
    }

    public boolean isActivo() {
        return activo;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    public int getAforoMaximo() {
        return aforoMaximo;
    }

    public void venderEntrada(double precio) {
        entradasVendidas++;
        sumaPrecios += precio;
    }

    public double calcularPrecioMedio() throws CeroEntradasExceptions {

        if (entradasVendidas == 0) {
            throw new CeroEntradasExceptions("No se puede calcular el precio medio porque no hay entradas vendidas.");
        }

        return sumaPrecios / entradasVendidas;
    }

    public double getPrecioBase() {
        return 0;
    }
}