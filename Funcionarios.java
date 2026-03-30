/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funcionarios;

/**
 *
 * @author Usuario
 */
public class Funcionarios {

    public static void main(String[] args) {
        Gerente g1 = new Gerente("Ricardo Adami", 8500.50,"TI - Desenvolvimento");
        
        System.out.println("Dados do Gerente");
        g1.exibirDados();

    }
    
}
