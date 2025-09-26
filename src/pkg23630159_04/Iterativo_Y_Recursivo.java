package pkg23630159_04;

import java.util.Scanner;

public class Iterativo_Y_Recursivo {

    private static int contador;
    static Scanner l = new Scanner(System.in);

    public static long FactorialIterativo(int n) {
        long f = 1, t1, t2, tt;
        t1 = System.nanoTime();
        for (int j = n; j > 1; j--) {
            f = f * j;
        }
        t2 = System.nanoTime();
        tt = t2 - t1;
        System.out.println("El factorial Iterativo fue de de " + n + " es " + f);
        System.out.println("El tiempo de ejecucion fue de  " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static long Factorial(int n) {
        if (n <= 1) {
            return 1;
        } else {
            return n * Factorial(n - 1);
        }
    }

    public static long FactorialRecursivo(int n) {
        long t1 = System.nanoTime();
        Factorial(n);
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("El factorial Recursivo de " + n + " es " + Factorial(n));
        System.out.println("El tiempo de ejecucion fue de " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static long SumaIterativa(int n) {

        long t1 = 0, t2 = 0, tt = 0;
        int f = 0;
        t1 = System.nanoTime();
        for (int j = n; j > 0; j--) {
            f = f + j;
        }
        t2 = System.nanoTime();
        tt = t2 - t1;
        System.out.println("La suma iterativa fue de de " + n + " es " + f);
        System.out.println("El tiempo de ejecucion fue de  " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static long Suma(int n) {
        if (n == 1) {
            return 1;
        } else {
            return n + Suma(n - 1);
        }
    }

    public static long sumaRecursiva(int n) {
        long t1 = System.nanoTime();
        Suma(n);
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("La suma recursiva es " + n + " es " + Suma(n));
        System.out.println("El tiempo de ejecucion fue de " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static long FibonacciIterativo(int n) {
        int a = 0, b = 1;
        long t1 = System.nanoTime();
        for (int i = 2; i < n; i++) {
            b = a + b;
            a = b - a;

        }
        System.out.println();
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("La serie de fibonacci Iterativo es ");
        Imprimirserie(n);
        System.out.println();
        System.out.println("El tiempo de ejecucion fue de  " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static long Fibonacci(int n) {
        if (n <= 1) {
            return n;
        } else {
            return Fibonacci(n - 1) + Fibonacci(n - 2);
        }

    }

    public static long FibonacciRecursivo(int n) {
        long t1 = System.nanoTime();
        Fibonacci(n);
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("La serie de fibonacci Recursivo es ");
        Imprimirserie(n);
        System.out.println();
        System.out.println("El tiempo de ejecucion fue de  " + tt + " nanosegundos");
        return tt;
    }

    public static void Imprimirserie(int n) {
        for (int i = 0; i <= n; i++) {
            System.out.print(Fibonacci(i) + " ");
        }
    }

    public static long SumaSuIterativa(int n, int m) {
        int mul = 0;
        long t1 = System.nanoTime();
        if (n == 0 || m == 0) {
            mul = 0;
        } else {

            for (int i = 1; i <= m; i++) {
                mul += n;
            }
        }
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("El resultado de la suma Sucesiva Iterativa es " + mul);
        System.out.println("El tiempo de ejecucion fue de " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static int SumaSucesiva(int n, int m) {

        if (m == 0) {
            return 0;
        } else {
            return n + SumaSucesiva(n, m - 1);
        }
    }

    public static long SumaSuRecursiva(int n, int m) {
        long t1 = System.nanoTime();
        SumaSucesiva(n, m);
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("El resultado de la suma Sucesiva Recursiva es " + SumaSucesiva(n, m));
        System.out.println("El tiempo de ejecucion fue de " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    public static long ResSuIterativa(int n, int d) {
        //  n = dividendo  d = divisor  //
        int contar = 0;
        long t1 = System.nanoTime();
        if (n % d == 0) {
            while (n >= d) {
                n = n - d;
                contar++;
            }
            System.out.println("Se restaron " + contar + " veces sin residuo");
        } else {
            while (n >= d) {
                n = n - d;
                contar++;
            }
            System.out.println("Se restaron " + contar + " veces con residuo de " + n);
        }
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("El tiempo de ejecucion de las restas sucesivas iterativas fue de: " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }

    private static int Restas(int n, int d) {
        if (n < d) {
            return n;
        } else {
            contador++;
            return Restas(n - d, d);
        }
    }

    public static long ResSuRecursiva(int n, int d) {
        contador = 0;
        int residuo = Restas(n, d);
        long t1 = System.nanoTime();
        if (n % d == 0) {
            System.out.println("Se restaron " + contador + " veces sin residuo");
        } else {
            System.out.println("Se restaron " + contador + " veces con residuo de " + residuo);
        }
        long t2 = System.nanoTime();
        long tt = t2 - t1;
        System.out.println("Tiempo de ejecucion de las restas sucesivas recursivas fue de: " + tt + " nanosegundos");
        System.out.println();
        return tt;
    }
}
