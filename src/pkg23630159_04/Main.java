/*
 * Proyecto: Comparación de Algoritmos Iterativos y Recursivos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que compara la eficiencia de implementaciones iterativas y recursivas de algoritmos fundamentales.
 */
package pkg23630159_04;

import java.util.*;

public class Main {
    
    static Scanner l = new Scanner(System.in);
    
    public static void main(String[] args) {
        Iterativo_Y_Recursivo Subclase = new Iterativo_Y_Recursivo();
        
        int n;
        int op = 0;
        System.out.println("Valor de N");
        n = l.nextInt();
        while (op != 6) {
            System.out.println("");
            System.out.println("1.Factorial ");
            System.out.println("2.Suma");
            System.out.println("3.Serie Fibonacci");
            System.out.println("4. Sumas Sucesivas (multiplicacion)");
            System.out.println("5. Restas sucesivas (Division)");
            System.out.println("6. Finalizar");
            op = l.nextInt();
            switch (op) {
                case 1:
                    if (Subclase.FactorialRecursivo(n) > Subclase.FactorialIterativo(n)) {
                        System.out.println("El factorial iterativo fue mas eficiente");
                    } else {
                        System.out.println("El Factorial recursivo fue mas eficiente");
                    }
                    break;
                case 2:
                    if (Subclase.sumaRecursiva(n) > Subclase.SumaIterativa(n)) {
                        System.out.println("La suma iterativa fue mas eficiente");
                    } else {
                        System.out.println("La suma recuriva fue mas eficiente");
                    }
                    break;
                case 3:
                    if (Subclase.FibonacciRecursivo(n) > Subclase.FibonacciIterativo(n)) {
                        System.out.println("El Fibonacci iterativo fue mas eficiente");
                    } else {
                        System.out.println("El Fibonacci recursivo fue mas eficiente");
                    }
                    break;
                case 4:
                    int m = 0;
                    System.out.println("Numero de veces que quiere sumar " + n);
                    m = l.nextInt();
                    if (Subclase.SumaSuRecursiva(n, m) > Subclase.SumaSuIterativa(n, m)) {
                        System.out.println("La suma Sucesiva iterativa fue mas eficiente");
                    } else {
                        System.out.println("La suma sucesiva recursiva fue mas eficiente");
                    }
                    break;
                case 5:
                    int d = 0;
                    System.out.println("Ingrese el numero que desea restar sucesivamente");
                    d = l.nextInt();
                    if (Subclase.ResSuRecursiva(n, d) > Subclase.ResSuIterativa(n, d)) {
                        System.out.println("Las restas Sucesivas iterativas fueron mas eficientes");
                    } else {
                        System.out.println("Las restas sucesivas recursivas fueron mas eficiente");
                    }                    
                    break;                
            }
        }
    }
}
