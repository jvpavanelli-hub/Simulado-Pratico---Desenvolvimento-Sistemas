/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package notificacoes;

/**
 *
 * @author Usuario
 */
public class Notificacoes {

    public static void main(String[] args) {
        Email e1 = new Email("contato@empresa.com", "Relatorio de vendas Marco");
        e1.enviar();
        
        System.out.println("        ");
        
        String textoLongo = ("Ola esta e uma mensagem extremamente longa criada apenas para testar se o nosso sistema de SMS esta realmente cortando o texto quando ele ultrapassa o limite de cento e sessenta caracteres que foi definido no enunciado do exercicio da aula de hoje");
        Sms s1 = new Sms("11 99856-4444", textoLongo);
        s1.enviar();

    }
    
}
