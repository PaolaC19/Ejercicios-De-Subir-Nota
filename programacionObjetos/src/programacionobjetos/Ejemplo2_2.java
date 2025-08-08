package programacionobjetos;

import java.util.Scanner;

public class Ejemplo2_2 {

    public static void main(String[] args) {
        
         Scanner in = new Scanner (System.in); 
        
        String nombre;
        char  genero;
        int edad; 
        double salario; 
        boolean transporte; 
 
        // Datos Solicitados
        
        System.out.println("Ingrese Nombre ");
        nombre = in.next();
        
        System.out.println("Ingrese genero ");
        genero = in.next().charAt(0);
        
        System.out.println("Ingrese Edad");
        edad = in.nextInt();
        
        System.out.println("Ingrese el Salario");
        salario = in.nextDouble();
        
        System.out.println("Tiene transporte verdadero = true, falso = false ");
        transporte = in.hasNextBoolean();
    
     // Imprimir los datos
     
        System.out.println("Su nombre es " + nombre );
        System.out.println("Su genero es " + genero );
        System.out.println("Usted tiene; " + edad + " años");
        System.out.println("Su salario es " + salario + " pesos" );
        System.out.println("Tiene Vehiculo " + transporte );
        
    }
    
}
