import javax.swing.*;
import javax.xml.transform.Source;
import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Ejercicio 1
        int integer = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero entero: "));

        if(integer > 10)
        {
            System.out.println("Es mauor que 10.");
        }

        // Ejercicio 2
        int age = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad: "));

        if(age >= 18)
        {
            System.out.println("Es mauor de edad.");
        }
        else
        {
            System.out.println("Es menor de edad.");
        }

        // Ejercicio 3
        String name = JOptionPane.showInputDialog("Ingrese su nombre: ");

        if(name.equals("Leo"))
        {
            System.out.println("La palabra es correcta.");
        }

        // Ejercicio 4
        int number;
        number = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero: "));

        if(number > 0)
        {
            System.out.println("El numero es positivo.");
        }
        else if(number < 0)
        {
            System.out.println("El numero es negativo.");
        }
        else
        {
            System.out.println("El numero es 0.");
        }
    }
}