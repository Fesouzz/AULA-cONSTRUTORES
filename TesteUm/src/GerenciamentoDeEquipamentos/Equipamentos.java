/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GerenciamentoDeEquipamentos;

/**
 *
 * @author Admin
 */
public class Equipamentos {
   
    String marca;
    String descri;
    int quantidade;
    

public Equipamentos (String marca, String descri, int quantidade){
 
    this.marca = marca;
    this.descri = descri;
    this.quantidade = quantidade;
    
    
}

public void info (){
    System.out.println("----Sistema de Gerenciamento---");
     System.out.println("Marca: " + marca);
     System.out.println("Descrição: " + descri);
     System.out.println("Quantidade: " + quantidade);
}
}

