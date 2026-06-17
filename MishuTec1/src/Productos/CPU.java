/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author USER
 */
public class CPU extends Producto {

    private int nucleos;
    private int hilos;
    private double frecuencia;

    public CPU(String nombre,
            double precio,
            int stock,
            int garantia,
            int nucleos,
            int hilos,
            double frecuencia) {

        super(nombre, precio, stock, garantia);

        this.nucleos = nucleos;
        this.hilos = hilos;
        this.frecuencia = frecuencia;
    }

    @Override
    public void mostrarInfo() {

        System.out.println("CPU: " + nombre);
        System.out.println("Nucleos: " + nucleos);
        System.out.println("Hilos: " + hilos);
        System.out.println("Frecuencia: " + frecuencia + "GHz");
        System.out.println("Garantia: " + garantia + " años");
        System.out.println("Precio: S/." + precio);
        System.out.println("Stock: " + stock);
    }
}
