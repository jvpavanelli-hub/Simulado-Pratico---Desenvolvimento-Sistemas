/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pagamtst;

/**
 *
 * @author Usuario
 */
public class PagamTst {

    public static void main(String[] args) {
    PagamentoCartao p1 = new PagamentoCartao(250.89, "1234567890123456");

        System.out.println("Verificacao Inicial");
        p1.exibirStatus();

        System.out.println("Processando");
        p1.processarPagamento();

        System.out.println("Verificacao Final");
        p1.exibirStatus();
    }
    
}
