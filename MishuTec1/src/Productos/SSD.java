/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author USER
 */
public class SSD extends Producto {

    private int capacidad;
    private int velocidad;

    public SSD(String nombre,
            double precio,
            int stock,
            int garantia,
            int capacidad,
            int velocidad) {

        super(nombre, precio, stock, garantia);

        this.capacidad = capacidad;
        this.velocidad = velocidad;
    }

    @Override
    public void mostrarInfo() {

        System.out.println("SSD: " + nombre);
        System.out.println("Capacidad: " + capacidad + "GB");
        System.out.println("Velocidad: " + velocidad + " MB/s");
        System.out.println("Garantia: " + garantia + " años");
        System.out.println("Precio: S/." + precio);
        System.out.println("Stock: " + stock);
    }
}  

