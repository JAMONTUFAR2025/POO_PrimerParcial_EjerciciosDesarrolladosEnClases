package Clases;

import java.util.Scanner;

public class LeerDatos
{
    public static void leerDatos()
    {
        Scanner sc = new Scanner(System.in);

        // Leer entero
        System.out.print("Numero: ");
        int num = sc.nextInt();

        // Leer float
        System.out.print("Numero: ");
        double num2 = sc.nextFloat();

        // Leer string
        System.out.print("Texto: ");
        String texto = sc.next();

        // Imprimir en consola
        System.out.println("Entero: " + num + ". Decimal: " + num2 + " Texto: " + texto);

        sc.close();
    }


}
