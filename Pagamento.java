/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagamtst;

/**
 *
 * @author Usuario
 */
public class Pagamento {
    String status;
    double valor;
    
    public Pagamento(double valor){
        this.valor = valor;
        this.status = "Pendente";
    }
    public void processarPagamento(){
        System.out.println("Processando pagamento");
    }
    
    public void exibirStatus(){
        System.out.println("Status atual: " + this.status);
    }
    
}
