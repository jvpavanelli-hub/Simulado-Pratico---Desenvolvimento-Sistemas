/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package usuarios;

/**
 *
 * @author Usuario
 */
public class SistemaUsuario {

    public static void main(String[] args) {
    Usuario user1 = new Usuario("admin", "4444", "Gerente", true);
    
    String tentativa = "4444";
    
    if (user1.autenticar(tentativa)){
        System.out.println("Login realizado com sucesso");
        
        System.out.println("Nivel de acesso: " + user1.nivelAcesso);
    }else{
        System.out.println("Falha na autenticacao ou usuario inativo");
    }
    
    user1.desativar();
  }
    
}
