/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package contatst;

/**
 *
 * @author Usuario
 */
public class ContaCorrente extends Conta{
    double limite;
    public ContaCorrente(double saldo, double limite){
        super(saldo);
        this.limite = limite;
    }
    @Override
    public void sacar(double valor){
        if (valor <= (this.saldo + this.limite)){
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso (usando limite se necessario)");
        }else{
            System.out.println("Saque negado. Vlaor excede o saldo e limite disponivel");
        }
    }
    
}
