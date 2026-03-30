/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notificacoes;

/**
 *
 * @author Usuario
 */
public class Notificacao {
    String destinatario;
    String mensagem;
    
    public Notificacao(String destinatario, String mensagem){
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }
    public void enviar(){
        System.out.println("Enviando mensagem para: " + destinatario);
        System.out.println("Conteudo: " + mensagem);
    }
    
}
