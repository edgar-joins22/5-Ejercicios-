/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Camion extends Vehiculo {

    private double capacidadCarga;

    // Constructor con validación
    public Camion(String marca, String modelo, double kilometraje, double capacidadCarga) {
        super(marca, modelo, kilometraje);
        setCapacidadCarga(capacidadCarga); // Usamos el setter para validar
    }

    // Getter y Setter con validación
    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        // Validación: capacidad de carga no puede ser negativa
        if (capacidadCarga < 0) {
            System.out.println("Error: La capacidad de carga no puede ser negativa. Se establecerá en 0.");
            this.capacidadCarga = 0;
        } else {
            this.capacidadCarga = capacidadCarga;
        }
    }
}
