/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veiculocarga;

/**
 *
 * @author Usuario
 */
public class Caminhao extends Veiculo{
    int numeroEixos;
    
    public Caminhao(String marca, double capacidadeCarga, int numeroEixos){
        
        super(marca, capacidadeCarga);
        this.numeroEixos = numeroEixos;
    }
    
    @Override
    public void exibirInfo(){
        System.out.println("Especificacoes do caminhao");
        System.out.println("Marca: " + this.marca);
        System.out.println("Carga suportada: " + this.capacidadeCarga + "t");
        System.out.println("Numero de eixos: " + numeroEixos);
    }
}