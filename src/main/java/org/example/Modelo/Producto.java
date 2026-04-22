package org.example.Modelo;

public class Producto {
    private String Nombre;
    private int Cantidad;
    private double precio;

    public Producto() {
    }

    public Producto(String nombre, int cantidad, double precio) {
        Nombre = nombre;
        Cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Producto{");
        sb.append("Nombre='").append(Nombre).append('\'');
        sb.append(", Cantidad=").append(Cantidad);
        sb.append(", precio=").append(precio);
        sb.append('}');
        return sb.toString();
    }
}
