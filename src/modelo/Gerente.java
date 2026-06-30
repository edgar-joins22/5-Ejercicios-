/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Gerente extends Empleado {

    private double bonusAnual;

    // Constructor
    public Gerente(String nombre, int edad, double salarioBase, double bonusAnual) {
        super(nombre, edad, salarioBase);
        this.bonusAnual = bonusAnual;
    }

    // Getter y Setter
    public double getBonusAnual() {
        return bonusAnual;
    }

    public void setBonusAnual(double bonusAnual) {
        this.bonusAnual = bonusAnual;
    }
}
