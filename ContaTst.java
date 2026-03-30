/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contatst;

/**
 *
 * @author Usuario
 */
public class ContaTst {

    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(100.000, 500.00);
        
        System.out.println("Saldo inical: R$ " + cc.saldo);
        
        cc.sacar(300.000);
        
        System.out.println("Saldo atual apos saque: R$ " + cc.saldo);

    }
    
}
