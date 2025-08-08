package programacionobjetos;

import java.util.Scanner;

public class Ejemplo2_3 {

    public static void main(String[] args) {
        
        Scanner in = new Scanner (System.in);
        
        double num1;
        double num2;
        double Resultado; 
        
        System.out.println(" Ingrese el primer numero");
        num1 = in.nextDouble();
        System.out.println(" Igrese el segundo numero" );
        num2 = in.nextDouble();
        
        Resultado = num1 + num2;
        System.out.println("");
        System.out.println("La suma del numero " + num1 + " y el numero " + num2 + " es igual a: " + Resultado );
        
                
    }
    
}
