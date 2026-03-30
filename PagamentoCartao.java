/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagamtst;

/**
 *
 * @author Usuario
 */
public class PagamentoCartao extends Pagamento {
    String numeroCartao;
    
    public PagamentoCartao(double valor, String numeroCartao) {
       super(valor);
       this.numeroCartao = numeroCartao;
   }
    
    @Override
    public void processarPagamento(){
        this.status = "Concluido";
        
        String ultimos4 = numeroCartao.substring(numeroCartao.length() - 4);
        
        System.out.println("Pagamento realizado com o cartao final: " + ultimos4);
    }
}
