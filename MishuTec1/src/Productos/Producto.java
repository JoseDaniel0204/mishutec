/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;
import Interfaces.Operaciones;

/**
 *
 * @author USER
 */
public abstract class Producto implements Operaciones {
    
    protected String nombre;
    protected double precio;
    protected int stock;
    protected int garantia;

    public Producto(String nombre,
            double precio,
            int stock,
            int garantia) {

        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.garantia = garantia;
    }

    // GET Y SET

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    @Override
    public void agregarStock(int cantidad) {
        stock += cantidad;
    }

    @Override
    public boolean vender(int cantidad) {

        if (stock >= cantidad) 
        {

            stock -= cantidad;
            return true;
        }

        return false;
    }

    public double calcularGarantiaExtra(int años) {

        return (años * 40);
    }

    
    @Override
    public abstract void mostrarInfo();
    }

    

