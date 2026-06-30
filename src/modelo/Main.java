/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. SISTEMA BANCARIO ===\n");
        probarSistemaBancario();

        System.out.println("\n=== 2. GESTIÓN DE VEHÍCULOS ===\n");
        probarGestionVehiculos();

        System.out.println("\n=== 3. CONTROL DE EMPLEADOS ===\n");
        probarControlEmpleados();

        System.out.println("\n=== 4. INVENTARIO DE TIENDA ===\n");
        probarInventarioTienda();

        System.out.println("\n=== 5. REGISTRO DE ESTUDIANTES ===\n");
        probarRegistroEstudiantes();
    }

    public static void probarSistemaBancario() {
        // Cuenta normal
        CuentaBancaria cuentaNormal = new CuentaBancaria("Juan Pérez", 1000);
        System.out.println("Cuenta de " + cuentaNormal.getTitular() + " - Saldo: $" + cuentaNormal.getSaldo());
        cuentaNormal.depositar(500);
        cuentaNormal.depositar(-100);  // Error
        cuentaNormal.retirar(300);
        cuentaNormal.retirar(2000);    // Error

        // Cuenta VIP
        CuentaVIP cuentaVIP = new CuentaVIP("María López", 2000, 1000);
        System.out.println("\nCuenta VIP de " + cuentaVIP.getTitular() + " - Saldo: $" + cuentaVIP.getSaldo()
                + ", Crédito: $" + cuentaVIP.getLimiteCredito());
        cuentaVIP.retirar(2500);  // Válido (usa crédito)
        cuentaVIP.retirar(1000);  // Error (excede límite)
    }

    public static void probarGestionVehiculos() {
        Vehiculo vehiculo = new Vehiculo("Toyota", "Corolla", 50000);
        System.out.println("Vehículo: " + vehiculo.getMarca() + " " + vehiculo.getModelo()
                + ", Kilometraje: " + vehiculo.getKilometraje());
        vehiculo.setKilometraje(-100);  // Error - se establecerá en 0
        System.out.println("Kilometraje corregido: " + vehiculo.getKilometraje());

        Camion camion = new Camion("Volvo", "FH", 75000, 25.5);
        System.out.println("\nCamión: " + camion.getMarca() + " " + camion.getModelo()
                + ", Kilometraje: " + camion.getKilometraje()
                + ", Capacidad: " + camion.getCapacidadCarga() + " toneladas");
        camion.setCapacidadCarga(-5);  // Error - se establecerá en 0
        System.out.println("Capacidad corregida: " + camion.getCapacidadCarga() + " toneladas");
    }

    public static void probarControlEmpleados() {
        Empleado empleado = new Empleado("Carlos Gómez", 22, 1500000);
        System.out.println("Empleado: " + empleado.getNombre() + ", Edad: " + empleado.getEdad()
                + ", Salario: $" + empleado.getSalarioBase());
        empleado.setEdad(16);  // Error - se establecerá en 18
        empleado.setSalarioBase(800000);  // Error - se establecerá al mínimo

        Gerente gerente = new Gerente("Ana Rodríguez", 35, 3000000, 5000000);
        System.out.println("\nGerente: " + gerente.getNombre() + ", Edad: " + gerente.getEdad()
                + ", Salario: $" + gerente.getSalarioBase()
                + ", Bonus: $" + gerente.getBonusAnual());
    }

    public static void probarInventarioTienda() {
        Producto producto = new Producto("Laptop", -500, 10);  // Precio negativo - se corrige
        System.out.println("Producto: " + producto.getNombre() + ", Precio: $" + producto.getPrecio()
                + ", Stock: " + producto.getStock());
        producto.vender(3);
        producto.vender(20);  // Error - stock insuficiente

        ProductoPerecedero perecedero = new ProductoPerecedero("Leche", 2.5, 15, "2026-12-31");
        System.out.println("\nProducto perecedero: " + perecedero.getNombre()
                + ", Precio: $" + perecedero.getPrecio()
                + ", Stock: " + perecedero.getStock()
                + ", Caducidad: " + perecedero.getFechaCaducidad());
        perecedero.vender(5);
    }

    public static void probarRegistroEstudiantes() {
        Persona persona = new Persona("Pedro Sánchez", "123456789", "pedro.email.com");  // Error - sin @
        System.out.println("Persona: " + persona.getNombre() + ", Correo: " + persona.getCorreo());

        EstudianteUniversitario estudiante = new EstudianteUniversitario(
                "Laura Torres", "987654321", "laura@universidad.edu", 8.5, 4
        );
        System.out.println("\nEstudiante: " + estudiante.getNombre()
                + ", Correo: " + estudiante.getCorreo()
                + ", Promedio: " + estudiante.getPromedioAcademico()
                + ", Semestre: " + estudiante.getSemestre());

        estudiante.setPromedioAcademico(12.0);  // Error - se establecerá en 5.0
        System.out.println("Promedio corregido: " + estudiante.getPromedioAcademico());
    }
}
