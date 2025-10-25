 
package Logica;
 
import Estructura_De_Datos.*;

public class NewMain {

     
    public static void main(String[] args) {

        FCola c = new FCola();
                Ronda ronda = new Ronda("Q1");
                ronda.agregarPiloto(new Piloto("Piloto", "Ferrari", 1));
                ronda.agregarPiloto(new Piloto("Piloto", "REd bull", 2));
                ronda.agregarPiloto(new Piloto("Piloto", "aston martin", 3));
                ronda.agregarPiloto(new Piloto("Piloto", "mc laren", 4));
           
               
                System.out.println(ronda);



    }
    
}
