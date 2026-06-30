/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */

public class CuentaVIP extends CuentaBancaria {

    private double limiteCredito;

    // Constructor
    public CuentaVIP(String titular, double saldo, double limiteCredito) {
        super(titular, saldo);
        this.limiteCredito = limiteCredito;
    }

    // Getter y Setter
    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    // Sobrescritura del método retirar
    @Override
    public void retirar(double monto) {
        double saldoDisponible = getSaldo() + limiteCredito;

        if (monto > saldoDisponible) {
            System.out.println("Error: Saldo insuficiente. Saldo disponible (incluyendo crédito): $" + saldoDisponible);
        } else {
            double nuevoSaldo = getSaldo() - monto;
            setSaldo(nuevoSaldo);
            System.out.println("Retiro exitoso. Nuevo saldo: $" + getSaldo());
        }
    }
}
