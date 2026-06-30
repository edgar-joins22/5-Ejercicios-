/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class EstudianteUniversitario extends Persona {

    private double promedioAcademico;
    private int semestre;

    // Constructor
    public EstudianteUniversitario(String nombre, String identificacion, String correo,
            double promedioAcademico, int semestre) {
        super(nombre, identificacion, correo);
        setPromedioAcademico(promedioAcademico);
        this.semestre = semestre;
    }

    // Getters y Setters con validación
    public double getPromedioAcademico() {
        return promedioAcademico;
    }

    public void setPromedioAcademico(double promedioAcademico) {
        // Validación: promedio debe estar entre 0.0 y 10.0
        if (promedioAcademico < 0.0 || promedioAcademico > 10.0) {
            System.out.println("Error: El promedio debe estar entre 0.0 y 10.0. Se establecerá en 5.0.");
            this.promedioAcademico = 5.0;
        } else {
            this.promedioAcademico = promedioAcademico;
        }
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}
