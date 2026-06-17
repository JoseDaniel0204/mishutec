/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class RegistroProducto {
    
    public static Producto crearProducto() {

        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== NUEVO PRODUCTO =====");
        System.out.println("1. RAM");
        System.out.println("2. SSD");
        System.out.println("3. CPU");
        System.out.println("4. Grafica");
        System.out.println("5. Fuente de Poder");
        System.out.println("6. Gabinete");
        System.out.print("Seleccione tipo: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("Stock: ");
        int stock = sc.nextInt();

        System.out.print("Garantia: ");
        int garantia = sc.nextInt();

        switch (tipo) {

            case 1:
                System.out.print("Capacidad GB: ");
                int capacidad = sc.nextInt();
                System.out.print("Frecuencia: ");
                int frecuencia = sc.nextInt();
                sc.nextLine();
                System.out.print("Tipo DDR: ");
                String tipoRam = sc.nextLine();
                return new Ram(nombre,precio,stock,garantia,capacidad,frecuencia,tipoRam);

            case 2:
                System.out.print("Capacidad SSD: ");
                int capacidadSSD = sc.nextInt();
                System.out.print("Velocidad: ");
                int velocidad = sc.nextInt();
                return new SSD(nombre,precio,stock,garantia,capacidadSSD,velocidad);

            case 3:
                System.out.print("Nucleos: ");
                int nucleos = sc.nextInt();
                System.out.print("Hilos: ");
                int hilos = sc.nextInt();
                System.out.print("Frecuencia GHz: ");
                double ghz = sc.nextDouble();
                return new CPU(nombre,precio,stock,garantia,nucleos,hilos,ghz);

            case 4:
                System.out.print("VRAM: ");
                int vram = sc.nextInt();
                sc.nextLine();
                System.out.print("Marca: ");
                String marca = sc.nextLine();
                return new Grafica(nombre,precio,stock,garantia,vram,marca);

            case 5:
                System.out.print("Potencia: ");
                int watts = sc.nextInt();
                sc.nextLine();
                System.out.print("Certificacion: ");
                String cert = sc.nextLine();
                return new FuentedePoder(nombre,precio,stock,garantia,watts,cert);

            case 6:
                sc.nextLine();
                System.out.print("Tipo gabinete: ");
                String tipoGab = sc.nextLine();
                System.out.print("Ventiladores: ");
                int ventiladores = sc.nextInt();
                return new Gabinete(nombre,precio,stock,garantia,tipoGab,ventiladores);
                
            default:
                System.out.println("Tipo invalido.");
                return null;
        }
    }
}
