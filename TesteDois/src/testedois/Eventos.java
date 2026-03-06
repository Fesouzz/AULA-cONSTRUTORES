/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testedois;

/**
 *
 * @author Admin
 */
public class Eventos {
    String nomedoEvento;
    String local;
    double valor;
    

public Eventos (String nomedoEvento, String local, double valor){
 
    this.nomedoEvento = nomedoEvento;
    this.local = local;
    this.valor = valor;
    
    
}

public void info (){
    System.out.println("----Sistema de Gerenciamento---");
     System.out.println("Nome do Evento: " + nomedoEvento);
     System.out.println("Local: " + local);
     System.out.println("O valor deste evento é: " + valor);
}
}
