package model;

public class Entradas {

    public Entradas(Concierto concierto, TipoEntrada tipoEntrada, int i) {
    }

    public enum Tipo {
        GRADA, VIP
    }

    private Concierto concierto;
    private Tipo tipo;

    public Entradas(Concierto concierto, Tipo tipo) {
        this.concierto = concierto;
        this.tipo = tipo;
    }

    public double getPrecioTotal() {
        if (tipo == Tipo.VIP) {
            return concierto.getPrecioBase() * 1.5;
        }
        return concierto.getPrecioBase();
    }

    public Concierto getConcierto() {
        return concierto;
    }

    public Tipo getTipo() {
        return tipo;
    }
}