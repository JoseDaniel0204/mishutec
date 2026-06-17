/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mishutec1;
//import Productos.*;
//import java.util.Scanner;
/**
 *
 * @author USER
 */
public class MishuTec1 
{
    public static void main(String[] args)
    {
        MenuPrincipal frm = new MenuPrincipal();

        frm.setVisible(true);
        /*Scanner sc = new Scanner(System.in);
        GestionVentas gestion = new GestionVentas();
        int numeroVenta = 1;
        // RAM
        gestion.agregarProducto(new Ram(
                "Kingston Fury", 150, 0, 3, 8, 3200, "DDR4"));
        gestion.agregarProducto(new Ram(
                "Corsair Vengeance", 250, 0, 4, 16, 3600, "DDR4"));
        gestion.agregarProducto(new Ram(
                "HyperX Beast", 450, 0, 5, 32, 5200, "DDR5"));
        // SSD
       gestion.agregarProducto(new SSD(
               "Kingston SSD", 180, 0, 3, 480, 500));
       gestion.agregarProducto(new SSD(
               "Samsung EVO", 350, 0, 4, 1000, 7000));
       gestion.agregarProducto(new SSD(
               "WD Black", 700, 0, 5, 2000, 7500));

        // CPU
       gestion.agregarProducto(new CPU(
               "Intel i5", 900, 0, 3, 10, 16, 4.8));
       gestion.agregarProducto(new CPU(
               "Intel i7", 1600, 0, 4, 16, 24, 5.2));
       gestion.agregarProducto(new CPU(
               "Ryzen 7", 1700, 0, 4, 12, 24, 5.0));

        // GRAFICAS
        gestion.agregarProducto(new Grafica(
                "RTX 3060", 1400, 0, 3, 12, "NVIDIA"));
        gestion.agregarProducto(new Grafica(
                "RTX 4070", 2800, 0, 4, 12, "NVIDIA"));
        gestion.agregarProducto(new Grafica(
                "RX 7900 XT", 3500, 0, 4, 20, "AMD"));

        // FUENTES
        gestion.agregarProducto(new FuentedePoder(
                "EVGA", 250, 0, 3, 600, "80+ Bronze"));
        gestion.agregarProducto(new FuentedePoder(
                "Corsair", 450, 0, 4, 750, "80+ Gold"));
        gestion.agregarProducto(new FuentedePoder(
                "Cooler Master", 600, 0, 5, 850, "80+ Platinum"));

        // GABINETES
        gestion.agregarProducto(new Gabinete(
                "Teros", 150, 0, 2, "Mid Tower", 3));
        gestion.agregarProducto(new Gabinete(
                "NZXT H510", 450, 0, 3, "ATX", 4));
        gestion.agregarProducto(new Gabinete(
                "Lian Li", 700, 0, 4, "Full Tower", 6));
        int opcion;
        do {
            System.out.println("\n===== TIENDA PC =====");
            System.out.println("1. Ver productos");
            System.out.println("2. Agregar productos");
            System.out.println("3. Vender");
            System.out.println("4. Historial ventas");
            System.out.println("5. Ver stock");
            System.out.println("6. Registrar nuevo producto");
            System.out.println("7. Salir");
            System.out.print("Seleccione: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    int categoria;
                    System.out.println("\n===== CATEGORIAS =====");
                    System.out.println("1. RAM");
                    System.out.println("2. SSD");
                    System.out.println("3. CPU");
                    System.out.println("4. Graficas");
                    System.out.println("5. Fuentes");
                    System.out.println("6. Gabinetes");
                    System.out.print("Seleccione que producto desea ver: ");
                    categoria = sc.nextInt();
                    System.out.println("\n===== PRODUCTOS =====");
                    for (int i = 0;
                            i < gestion.getProductos().size();
                            i++) {
                        Producto p = gestion.getProductos().get(i);
                        switch (categoria) {
                            case 1:
                               if (p instanceof Ram) {
                                    System.out.println(
                                            "\nID: " + i);
                                    p.mostrarInfo();
                                }
                                break;
                            case 2:
                                if (p instanceof SSD) {
                                    System.out.println(
                                            "\nID: " + i);
                                    p.mostrarInfo();
                                }
                                break;
                            case 3:
                                if (p instanceof CPU) {
                                    System.out.println(
                                            "\nID: " + i);
                                    p.mostrarInfo();
                                }
                                break;
                            case 4:
                                if (p instanceof Grafica) {
                                    System.out.println(
                                            "\nID: " + i);
                                    p.mostrarInfo();
                                }
                                break;
                            case 5:
                                if (p instanceof FuentedePoder) {

                                    System.out.println("\nID: " + i);
                                    p.mostrarInfo();
                                }
                                break;
                            case 6:
                                if (p instanceof Gabinete) {
                                    System.out.println("\nID: " + i);
                                    p.mostrarInfo();
                                }
                                break;
                            default:
                                System.out.println(
                                        "Categoria invalida.");
                        }
                    }
                    break;
                case 2:
                    for (int i = 0;
                            i < gestion.getProductos().size();
                            i++) {
                        System.out.println(i + ". "
                                + gestion.getProductos()
                                        .get(i).getNombre()
                                + " | Stock: "
                                + gestion.getProductos()
                                        .get(i).getStock());
                    }
                    System.out.print("Producto: ");
                    int idStock = sc.nextInt();
                    System.out.print("Cantidad: ");
                    int cantAgregar = sc.nextInt();
                    gestion.agregarStock(
                            idStock,
                            cantAgregar);
                    System.out.println("Stock agregado.");
                    break;
                case 3:
                    gestion.limpiarCarrito();
                    double totalCompra = 0;
                    String continuar;
                    gestion.agregarHistorial(
                            "\n===== VENTA "
                            + numeroVenta
                            + " =====");
                    do {
                        System.out.println(
                                "\n===== PRODUCTOS =====");
                        for (int i = 0;
                                i < gestion.getProductos().size();
                                i++) {
                            System.out.println(i + ". "
                                    + gestion.getProductos()
                                            .get(i).getNombre()
                                    + " | S/."
                                    + gestion.getProductos()
                                            .get(i).getPrecio()
                                    + " | Stock: "
                                    + gestion.getProductos()
                                            .get(i).getStock());
                        }
                        System.out.print(
                                "Seleccione producto: ");
                        int idVenta = sc.nextInt();
                        System.out.print("Cantidad: ");
                        int cantidad = sc.nextInt();
                        Producto p =
                                gestion.getProductos()
                                        .get(idVenta);
                        if (p.vender(cantidad)) {
                            double subtotal =
                                    p.getPrecio()
                                    * cantidad;
                            double garantiaExtra = 0;
                            System.out.print(
                                    "Desea garantia extendida? (si/no): ");
                            String garantia = sc.next();
                            if (garantia.equalsIgnoreCase("si")) {
                                System.out.print(
                                        "Cuantos años extra?: ");
                                int años = sc.nextInt();
                                garantiaExtra =
                                        p.calcularGarantiaExtra(años);
                            }
                            double totalProducto =
                                    subtotal + garantiaExtra;
                            totalCompra += totalProducto;
                            String compra =
                                    "\nProducto: "
                                    + p.getNombre()
                                    + "\nCantidad: "
                                    + cantidad
                                    + "\nPrecio producto: S/."
                                    + subtotal
                                    + "\nGarantia extra: S/."
                                    + garantiaExtra
                                    + "\nTotal producto: S/."
                                    + totalProducto;
                            gestion.agregarCarrito(compra);
                            gestion.agregarHistorial(compra);
                            System.out.println(
                                    "\nCompra realizada.");
                        } else {
                            System.out.println(
                                    "\nNo hay suficiente stock.");
                        }
                        System.out.print(
                                "\nDesea seguir comprando? (si/no): ");
                        continuar = sc.next();
                    } while (
                            continuar.equalsIgnoreCase("si"));
                    gestion.agregarHistorial(
                            "\nTOTAL VENTA: S/."
                            + totalCompra);
                    System.out.println("\n===== BOLETA =====");
                    for (String item :
                            gestion.getCarrito()) {
                        System.out.println(item);
                    }
                    System.out.println(
                            "\nTOTAL A PAGAR: S/."
                            + totalCompra);
                    numeroVenta++;
                    break;
                case 4:
                    System.out.println(
                            "\n===== HISTORIAL =====");
                    for (String venta :
                            gestion.getHistorial()) {
                        System.out.println(venta);
                    }
                    break;
                case 5:
                    System.out.println("\n===== STOCK =====");
                    for (Producto p :
                            gestion.getProductos()) {
                        System.out.println(
                                p.getNombre()
                                + " -> "
                                + p.getStock());
                    }
                    break;
                case 6:
                    Producto nuevo = RegistroProducto.crearProducto();
                    if (nuevo != null) {
                        gestion.agregarProducto(nuevo);
                        System.out.println("Producto agregado correctamente.");
                    }
                    break;
                case 7: 
                    System.out.println(
                            "Programa finalizado.");
                    break;
                default:
                    System.out.println(
                            "Opcion invalida.");
            }
        } while (opcion != 7);*/
    }
}