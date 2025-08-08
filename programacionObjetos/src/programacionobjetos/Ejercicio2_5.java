package programacionobjetos;

import java.util.Scanner;

public class Ejercicio2_5 {

    public static void main(String[] args) {
        
        Scanner in = new Scanner (System.in);
        
        double num1, num2, resultado;
        
        System.out.println("Ingrese el primer numero ");
        num1 = in.nextDouble();
        System.out.println("Ingrese el segundo numero ");
        num2 = in.nextDouble();
        
        resultado = num1 * num2;
        
        System.out.println("");
        System.out.println(" La multiplicacion del numero " + num1 + " y el numero " + num2 + " es igual a: " + resultado );
     
        
    }
    
}
