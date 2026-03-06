/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testetres;

/**
 *
 * @author Admin
 */
public class MaterialEscolar {
    String nome;
    String marca;
    String cor;
    int quantidade;
    

public MaterialEscolar (String nome, String marca, String cor, int quantidade){
 
    this.nome = nome;
    this.marca = marca;
    this.cor = cor;
    this.quantidade = quantidade;
    
    
}

public void info (){
     System.out.println("----Sistema de Gerenciamento---");
     System.out.println("Nome: " + nome);
     System.out.println("Marca: " + marca);
     System.out.println("A cor deste material é: " + cor);
     System.out.println("A quantidade disponível é: " + quantidade);
}
}
