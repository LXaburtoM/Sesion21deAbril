package org.example.servicos;

import org.example.Modelo.Producto;
import org.example.interfaces.ProductoInterface;

import java.util.ArrayList;
import java.util.List;

public class ProductoServicio implements ProductoInterface{
    @Override
    public void agregarProducto(String nombre, int cantidad, double precio) {
        this.productos.add(new Producto(nombre, cantidad, precio));
    }
    private List<Producto> productos;

    public ProductoServicio(){
        this.productos = new ArrayList<>();
        return;
    }
    @Override
    public java.util.List<org.example.Modelo.Producto> getProducto() {
        return productos;

    }


    public double getMontoTotal() {
        double montoTotal = 0.0;
        for (Producto producto : productos) {
            montoTotal += producto.getCantidad() * producto.getPrecio();
        }
        return montoTotal;
    }
}
