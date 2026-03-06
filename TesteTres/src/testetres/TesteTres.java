/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testetres;

/**
 *
 * @author Admin
 */
public class TesteTres {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MaterialEscolar me1 = new MaterialEscolar ("Marca texto", "Stabillo", "Rosa", 60);
        me1.info();
        
        MaterialEscolar me2 = new MaterialEscolar ("Caneta esferográfica", "Bic", "Azul", 100);
        me2.info();
    }
    
}
