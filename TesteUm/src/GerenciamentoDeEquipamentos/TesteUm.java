/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GerenciamentoDeEquipamentos;

/**
 *
 * @author Admin
 */
public class TesteUm  {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Equipamentos e1 = new Equipamentos ("Taiff", "A chapinha com melhor tecnologia do mercado",20);
        e1.info();
        
        Equipamentos e2 = new Equipamentos ("Dyson", "Secador multifuncional de alto nível", 40);
        e2.info();
       
    }
    
}
