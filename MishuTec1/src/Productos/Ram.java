/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author USER
 */
public class Ram extends Producto 
{
    private int capacidad;
    private int frecuencia;
    private String tipoDDR;

    public Ram(String nombre,
            double precio,
            int stock,
            int garantia,
            int capacidad,
            int frecuencia,
            String tipoDDR) {

        super(nombre, precio, stock, garantia);

        this.capacidad = capacidad;
        this.frecuencia = frecuencia;
        this.tipoDDR = tipoDDR;
    }

    @Override
    public void mostrarInfo() {

        System.out.println("RAM: " + nombre);
        System.out.println("Capacidad: " + capacidad + "GB");
        System.out.println("Frecuencia: " + frecuencia + "MHz");
        System.out.println("Tipo: " + tipoDDR);
        System.out.println("Garantia: " + garantia + " años");
        System.out.println("Precio: S/." + precio);
        System.out.println("Stock: " + stock);
    }
}



   
    

