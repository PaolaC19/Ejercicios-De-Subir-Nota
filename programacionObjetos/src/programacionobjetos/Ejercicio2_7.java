package programacionobjetos;

import java.util.Scanner;

public class Ejercicio2_7 {

    public static void main(String[] args) {
    
    Scanner in = new Scanner (System.in);
    
    int color1, color2;
    String Resultado;
    
    color1 = 0;
    color2 = 0;
    Resultado = null;
    
        System.out.println(" _____MENU_____ ");
        System.out.println("\n1. Amarillo");
        System.out.println("2. Azul ");
        System.out.println("3. Rojo");
        
        
        System.out.println("Seleccione el primer numero de color ");
        color1 = in.nextInt();
        System.out.println("Seleccione el segundo numero de color ");
        color2 = in.nextInt(); 
        
        if ((color1 <=3 && color1 >0 ) &&(color2 <=3 && color2 >0)) {
        if (color1 != color2) {
            if ((color1 == 1 && color2 == 2 ) || (color2 == 1 && color1 == 2 )){
                Resultado = "verde";     
            }
            if ((color1 == 2 && color2 == 3 ) || (color2 == 2 && color1 == 3)){
                Resultado = "Violeta";
            }
            if ((color1 == 1 && color2 == 3 ) || (color2 == 1 && color1 == 3 )){
                Resultado = "Naranja"; 
            }
           } else {
            
            if (color1==1) {
                Resultado = "Amarillo";
            }
            if (color1==2){
                Resultado = "Azul";
            }
            if (color1==3){
                Resultado = "Rojo";
            }
         Resultado = Resultado + "Seleccionar el mismo color: ";
        }
            
            System.out.println("El color es: " + Resultado);
            
          } else { 
            
            System.out.println("En el menu no se encuentra el color");
        }
       
        
          
    }
    
}
