/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Persona {

    private String nombre;
    private String identificacion;
    private String correo;

    // Constructor
    public Persona(String nombre, String identificacion, String correo) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        setCorreo(correo);
    }

    // Getters y Setters con validación
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        // Validación: debe contener '@'
        if (correo == null || !correo.contains("@")) {
            System.out.println("Error: El correo debe contener el carácter '@'. Se establecerá un correo por defecto.");
            this.correo = "correo@invalido.com";
        } else {
            this.correo = correo;
        }
    }
}
