/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author USER
 */
public class FuentedePoder extends Producto {

    private int watts;
    private String certificacion;

    public FuentedePoder(String nombre,
            double precio,
            int stock,
            int garantia,
            int watts,
            String certificacion) {

        super(nombre, precio, stock, garantia);

        this.watts = watts;
        this.certificacion = certificacion;
    }

    @Override
    public void mostrarInfo() {

        System.out.println("Fuente: " + nombre);
        System.out.println("Potencia: " + watts + "W");
        System.out.println("Certificacion: " + certificacion);
        System.out.println("Garantia: " + garantia + " años");
        System.out.println("Precio: S/." + precio);
        System.out.println("Stock: " + stock);
    }
}
