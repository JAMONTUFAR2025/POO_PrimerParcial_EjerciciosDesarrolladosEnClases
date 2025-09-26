package Clases;

import java.util.Scanner;

public class CondicionalSwitch
{
    public static void condicionalSwitch()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Opciones de Trolle:");
        System.out.println("1.  Saludo");
        System.out.println("2.  Firmes");
        System.out.println("3.  Descanso");
        System.out.println("-1. Salir");
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();

        switch (opcion)
        {
            case 1:
                System.out.println("Saludo... UNO");
                break;
            case 2:
                System.out.println("Atencion... FIRMES.");
                break;
            case 3:
                System.out.println("Adiscresion... DESCANSO.");
                break;
            default:
                System.out.println("Pueden retirarse...");
        }
    }
}
