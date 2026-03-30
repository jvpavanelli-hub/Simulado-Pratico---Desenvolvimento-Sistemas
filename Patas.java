/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package patas;

/**
 *
 * @author Usuario
 */
public class Patas {

  
    public static void main(String[] args) {
        
        Leao meuLeao = new Leao();
        meuLeao.nome = "Bayle";
        meuLeao.habitat = "Deserto";
        meuLeao.idade = "10 anos";
        
        Arara minhaArara = new Arara();
        minhaArara.nome = "Suzan";
        minhaArara.habitat = "Floresta Tropical";
        minhaArara.idade = "7 anos";
        
        meuLeao.Rugiu();
        
        System.out.println();
        
        minhaArara.Cantou();
        
    }
    
}
