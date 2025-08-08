package programacionobjetos;

import java.util.Scanner;


public class Ejercicio2_6 {

    
    public static void main(String[] args) {
        
        Scanner in = new Scanner (System.in);
        
        int num1, num2, resultado; 
        
        System.out.println("Ingrese el primer numero ");
        num1 = in.nextInt();
        System.out.println("Ingrese el segundo numero ");
        num2 = in.nextInt();
        
        if (num2 == 0){
            System.out.println("Error");
       } else { 
        resultado = num1 / num2;
        
            System.out.println(" ");
            System.out.println("La division del numero " + num1 + " entre el numero " + num2 + " es: " + resultado);
        
        }
    }
    
}
