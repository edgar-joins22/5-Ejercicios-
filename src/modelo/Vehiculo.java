/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Vehiculo {

    private String marca;
    private String modelo;
    private double kilometraje;

    // Constructor con validación
    public Vehiculo(String marca, String modelo, double kilometraje) {
        this.marca = marca;
        this.modelo = modelo;
        setKilometraje(kilometraje); // Usamos el setter para validar
    }

    // Getters y Setters con validación
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        // Validación: kilometraje no puede ser negativo
        if (kilometraje < 0) {
            System.out.println("Error: El kilometraje no puede ser negativo. Se establecerá en 0.");
            this.kilometraje = 0;
        } else {
            this.kilometraje = kilometraje;
        }
    }
}
