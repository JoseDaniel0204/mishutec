/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

/**
 *
 * @author USER
 */
public class Grafica extends Producto {

    private int vram;
    private String chipset;

    public Grafica(String nombre,
            double precio,
            int stock,
            int garantia,
            int vram,
            String chipset) {

        super(nombre, precio, stock, garantia);

        this.vram = vram;
        this.chipset = chipset;
    }

    @Override
    public void mostrarInfo() {

        System.out.println("Grafica: " + nombre);
        System.out.println("VRAM: " + vram + "GB");
        System.out.println("Chipset: " + chipset);
        System.out.println("Garantia: " + garantia + " años");
        System.out.println("Precio: S/." + precio);
        System.out.println("Stock: " + stock);
    }
}
