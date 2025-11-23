/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicatres;

/**
 *
 * @author luis eduardo peña garza 2099108
 */
    

public class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;
    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("El saldo inicial no puede ser negativo. Se asigna 0.");
            this.saldo = 0;
        }
    }

    /**
     * @return the numeroCuenta
     */
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * @param numeroCuenta the numeroCuenta to set
     */
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    /**
     * @return the titular
     */
    public String getTitular() {
        return titular;
    }

    /**
     * @param titular the titular to set
     */
    public void setTitular(String titular) {
        this.titular = titular;
    }

    /**
     * @return the saldo
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * @param saldo the saldo to set
     */
    public void setSaldo(double saldo) {
        if (saldo >= 0)
            this.saldo = saldo;
        else
            System.out.println("El saldo no puede ser negativo");
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Deposito exitoso de $" + monto + " en ventanilla.");
        } else {
            System.out.println("Monto invalido para depositar.");
        }
    }

    public void depositarOxxo(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            this.saldo -=15;//comisión del oxxo
            System.out.println("Deposito en oxxo de $" + monto);
        } else {
            System.out.println("Monto inválido para depositar en oxxo.");
        }
    }

    public void depositarBancaOnline(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Deposito banca online exitoso de $" + monto);
        } else {
            System.out.println("Monto invalido para depositar en banca online.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso de $" + monto);
        } else {
            System.out.println("Saldo insuficiente o monto inválido");
        }
    }
}
