/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Empleado {

    private String nombre;
    private int edad;
    private double salarioBase;
    private static final double SALARIO_MINIMO = 1160000; // Salario mínimo en Colombia 2026

    // Constructor
    public Empleado(String nombre, int edad, double salarioBase) {
        this.nombre = nombre;
        setEdad(edad);
        setSalarioBase(salarioBase);
    }

    // Getters y Setters con validación
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        // Validación: empleado debe ser mayor o igual a 18 años
        if (edad < 18) {
            System.out.println("Error: El empleado debe ser mayor de edad (18 años o más). Se establecerá en 18.");
            this.edad = 18;
        } else {
            this.edad = edad;
        }
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        // Validación: salario no puede ser inferior al mínimo legal
        if (salarioBase < SALARIO_MINIMO) {
            System.out.println("Error: El salario no puede ser inferior al salario mínimo legal ($" + SALARIO_MINIMO + ").");
            System.out.println("Se establecerá al salario mínimo.");
            this.salarioBase = SALARIO_MINIMO;
        } else {
            this.salarioBase = salarioBase;
        }
    }
}
