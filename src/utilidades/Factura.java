package utilidades;

import articulos.Articulo;
import usuarios.Cliente;

public class Factura {
    private Articulo articulo;
    private Cliente cliente;
    private double numArticulos;
    private double dias;

    public Factura(Articulo articulo, Cliente cliente, int numArticulos, int dias) {
        this.articulo = articulo;
        this.cliente = cliente;
        this.numArticulos = numArticulos;
        this.dias = dias;
    }

    public Factura() {
    }

    public Factura(Articulo articulo, Cliente cliente, int numArticulos) {
        this.articulo = articulo;
        this.cliente = cliente;
        this.numArticulos = numArticulos;
        this.dias = 7;
    }

    public double getPrecioTotal(){
        return this.articulo.getPrecioBase() * numArticulos * dias;
    }
    @Override
    public String toString(){
        return "Factura para " + cliente.getNombreUsuario() + " total: " + getPrecioTotal() + "€";
    }
}

