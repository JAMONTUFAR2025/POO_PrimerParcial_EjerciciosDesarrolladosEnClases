package Clases;

import java.util.Scanner;

public class CondicionalIf
{
    public static void condicionalIf()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de X: ");
        int x = sc.nextInt();

        if(x % 2 == 0)
            System.out.println("El valor de " + x + ": PAR");
        else
            System.out.println("El valor de " + x + ": IMPAR");
    }
}
