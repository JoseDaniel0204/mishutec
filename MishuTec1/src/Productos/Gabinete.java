/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author USER
 */
public class Gabinete extends Producto {

    private String tamaño;
    private int ventiladores;

    public Gabinete(String nombre,
            double precio,
            int stock,
            int garantia,
            String tamaño,
            int ventiladores) {

        super(nombre, precio, stock, garantia);

        this.tamaño = tamaño;
        this.ventiladores = ventiladores;
    }

    @Override
    public void mostrarInfo() {

        System.out.println("Gabinete: " + nombre);
        System.out.println("Tamaño: " + tamaño);
        System.out.println("Ventiladores: " + ventiladores);
        System.out.println("Garantia: " + garantia + " años");
        System.out.println("Precio: S/." + precio);
        System.out.println("Stock: " + stock);
    }
}
