/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notificacoes;

/**
 *
 * @author Usuario
 */
public class Sms extends Notificacao {
    public Sms(String destinatario, String mensagem){
        super(destinatario, mensagem);
    }
    
    @Override
    public void enviar(){
        System.out.println("Enviando Sms para: " + destinatario);
        
        if(this.mensagem.length() > 160){
            String mensagemCortada = this.mensagem.substring(0, 160);
            System.out.println("Conteudo (Truncado): " + mensagemCortada);
        }else{
            System.out.println("Conteudo: " + mensagem);
        }
    }
    
}
