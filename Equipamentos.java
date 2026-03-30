/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package equitst;


public class Equipamentos {
    String nome;
    String modelo;
    
    public Equipamentos(String nome, String modelo){
        this.nome = nome;
        this.modelo = modelo;    
    }
    
    public void exibirDados(){
        System.out.println("nome: " + nome);
        System.out.println("modelo: " + modelo);
    }
    
}
