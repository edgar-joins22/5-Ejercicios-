/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Producto {

    private String nombre;
    private double precio;
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        setPrecio(precio);
        this.stock = stock;
    }

    // Getters y Setters con validación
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
        // Validación: precio debe ser estrictamente positivo
        if (precio <= 0) {
            System.out.println("Error: El precio debe ser mayor que cero. Se establecerá en 1.0.");
            this.precio = 1.0;
        } else {
            this.precio = precio;
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Método para vender
    public void vender(int cantidad) {
        if (cantidad > stock) {
            System.out.println("Error: Stock insuficiente. Stock disponible: " + stock + " unidades.");
        } else {
            stock -= cantidad;
            System.out.println("Venta exitosa. Stock restante: " + stock + " unidades.");
        }
    }
}
