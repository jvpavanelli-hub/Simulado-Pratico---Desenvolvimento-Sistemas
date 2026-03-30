/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

/**
 *
 * @author Usuario
 */
public class Usuario {
    String login;
    String senha;
    String nivelAcesso;
    boolean ativo;
    
    public Usuario(String login, String senha, String nivelAcesso, boolean ativo){
        this.login = login;
        this.senha = senha;
        this.nivelAcesso = nivelAcesso;
        this.ativo = ativo;
    }
    public boolean autenticar(String senhaInformada){
        if (this.senha.equals(senhaInformada)&& this.ativo == true){
            return  true;
        }else{
            return false;
        }
    }
    public void desativar(){
        this.ativo = false;
        System.out.println("Usuario " + this.login + "foi desativado");
    }
}
