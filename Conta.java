/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contatst;

/**
 *
 * @author Usuario
 */
public class Conta {
    double saldo;
    
    public Conta(double saldo){
        this.saldo += saldo;
    }
    
    public void depositar(double valor){
        this.saldo += valor;
        System.out.println("Deposito de R$ : " + valor + " realizado");
    }
    public void sacar(double valor){
        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado");
        }else{
            System.out.println("Saldo insuficinate para o saque de R$ " + valor);
        }
    }
    
}
