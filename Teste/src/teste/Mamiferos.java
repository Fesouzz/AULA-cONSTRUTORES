/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teste;

/**
 *
 * @author Admin
 */
public class Mamiferos {
   
    String nome;
    int idade;
    String tipoDePelo;
    

public Mamiferos(String nome, int idade, String tipoDePelo){
    this.nome = nome;
    this.idade = idade;
    this.tipoDePelo = tipoDePelo;
}

public void info (){
    System.out.println("----Sistema de Gerenciamento---");
     System.out.println("Nome: " + nome);
     System.out.println("Idade: " + idade);
     System.out.println("Tipo de Pelo: " + tipoDePelo);
}
}


