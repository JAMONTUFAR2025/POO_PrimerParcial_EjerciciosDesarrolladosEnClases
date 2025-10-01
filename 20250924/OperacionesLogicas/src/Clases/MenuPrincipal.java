package Clases;

import java.util.Scanner;

public class MenuPrincipal
{
    public static void menuPrincipal()
    {
        Scanner sc = new Scanner(System.in);
        int op = 0;

        while(op != -1)
        {
            System.out.println("Menu Princial");
            System.out.println("1.  Condicional if");
            System.out.println("2.  Condicional switch");
            System.out.println("3.  Ciclo for");
            System.out.println("4.  Leer datos");
            System.out.println("-1. Para Salir");
            System.out.println("Opcion: ");
            op = sc.nextInt();

            switch(op)
            {
                case 1:
                    CondicionalIf.condicionalIf();
                    break;
                case 2:
                    CondicionalSwitch.condicionalSwitch();
                    break;
                case 3:
                    CicloFor.cicloFor();
                    break;
                case 4:
                    LeerDatos.leerDatos();
                    break;
                case -1:
                    System.out.println("Ay ternurita... ya me voy");
                    break;
                default:
                    System.out.println("No viste que solo podes ingresar 1, 2, 3, 4 y -1?");
            }

            // Pausa
            try {
                // Pausa la ejecución del hilo actual por 1000 milisegundos (1 segundo)
                Thread.sleep(3000);

            } catch (InterruptedException e) {
                // Este código se ejecuta si el hilo es interrumpido mientras duerme.
                // Es buena práctica restablecer el estado de interrupción.
                Thread.currentThread().interrupt();
                System.err.println("La pausa fue interrumpida.");
            }
        }
    }
}
