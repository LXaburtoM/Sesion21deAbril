package org.example;

import org.example.Modelo.Producto;
import org.example.interfaces.ProductoInterface;
import org.example.servicos.ProductoServicio;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ProductoServicio productos = new ProductoServicio();


       productos.agregarProducto( "Café", 10, 2.5);
        productos.agregarProducto( "Té", 5, 1.5);

        System.out.println("FActura");

        System.out.println(productos.getProducto());

        System.out.println("Total a pagar" + productos.getMontoTotal());

    }

}