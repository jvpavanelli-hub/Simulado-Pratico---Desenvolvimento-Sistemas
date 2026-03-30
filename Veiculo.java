/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veiculocarga;

/**
 *
 * @author Usuario
 */
public class Veiculo {
    String marca;
    double capacidadeCarga;
    
    public Veiculo(String marca, double capacidadeCarga){
        this.marca = marca;
        this.capacidadeCarga = capacidadeCarga; 
    }
    
    public void exibirInfo(){
        System.out.println("Marca: " + marca);
        System.out.println("Capacidade de carga: " + capacidadeCarga);
    }
    
}
