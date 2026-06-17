/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

import java.util.ArrayList;

public class GestionVentas {

    private ArrayList<Producto> productos;
    private ArrayList<String> historial;
    private ArrayList<String> carrito;

    public GestionVentas() 
    {

        productos = new ArrayList<>();
        historial = new ArrayList<>();
        carrito = new ArrayList<>();
    }

    // GETTERS

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public ArrayList<String> getHistorial() {
        return historial;
    }

    public ArrayList<String> getCarrito() {
        return carrito;
    }

    // AGREGAR PRODUCTOS

    public void agregarProducto(Producto p) {

        productos.add(p);
    }

    // AGREGAR STOCK

    public void agregarStock(int id, int cantidad) {

        productos.get(id).agregarStock(cantidad);
    }

    // AGREGAR HISTORIAL

    public void agregarHistorial(String venta) {

        historial.add(venta);
    }

    // AGREGAR CARRITO

    public void agregarCarrito(String compra) {

        carrito.add(compra);
    }

    // LIMPIAR CARRITO

    public void limpiarCarrito() {

        carrito.clear();
    }
}