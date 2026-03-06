/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testedois;

/**
 *
 * @author Admin
 */
public class TesteDois {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Eventos e1 = new Eventos ("Show 50cent", "Allianz Parque", 469.000 );
        e1.info();
        
        Eventos e2 = new Eventos ("Bienal", "Pavilhão do Distrito Anhembi", 365.000);
        e2.info();
       
    }
    
}
