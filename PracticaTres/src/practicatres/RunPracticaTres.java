/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicatres;

/**
 *
 * @author luise
 */
public class RunPracticaTres {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CuentaBancaria cuentaBanamex = new CuentaBancaria("98765432", "Jhon Cena", 5000);
        System.out.println("Cuenta: " + cuentaBanamex.getNumeroCuenta());
        System.out.println("Titular: " + cuentaBanamex.getTitular());
        System.out.println("Saldo: $" + cuentaBanamex.getSaldo());
        
        System.out.println("saldo inicial: " + cuentaBanamex.getSaldo());
        cuentaBanamex.depositar(500);
        System.out.println("despues del deposito: " + cuentaBanamex.getSaldo());
        cuentaBanamex.depositarOxxo(700);
        System.out.println("despues del deposito en oxxo: " + cuentaBanamex.getSaldo());
        cuentaBanamex.depositarBancaOnline(1200);
        System.out.println("despues del deposito en banca online: " + cuentaBanamex.getSaldo());
        cuentaBanamex.retirar(400);
        System.out.println("despues del retiro: " + cuentaBanamex.getSaldo());
        cuentaBanamex.retirar(6500);
    }
}
