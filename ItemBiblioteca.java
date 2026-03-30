/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

/**
 *
 * @author Usuario
 */
public class ItemBiblioteca {
    String titulo;
    String autor;
    
    public ItemBiblioteca(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }
    
    public void exibirDetalhes(){
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Autor: " + this.autor);
    }
}
