import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

//        String nombre;
//        int n1;
//        int n2;
//        int n3;
//
//        n1 = 10;
//        n2 = 20;
//        n3 = 50;
//        int tabla;
//        nombre = "Alejandro";
//
//        n1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 1: "));
//        n2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 2: "));
//        n3 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese Nota 3: "));
//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.print("Hola " + nombre);
//        System.out.print(" Nota 1: " + n1);
//        System.out.print(" Nota 2: " + n2);
//        System.out.println(" Nota 3: " + n3);
//        System.out.println("Nota final: " + (n1 + n2 + n3) / 3);
//
//
//
//        System.out.println("Tablas de Multiplicar");
//        tabla = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la tabla que desa ver: "));
//        System.out.println("Tabla del " + tabla);
//
//        for(int i = 1; i <= 10; i++)
//        {
//            System.out.println(tabla + " x " + i + " = " + (tabla * i));
//        }

        String nombre;
        int cantidad;
        double precio, isv, total;

        System.out.println("INGRESAR UN PRODUCTO");
        nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto.");
        precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio del producto."));
        cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el cantidad del producto."));

        isv = cantidad * precio * 0.15;

        total = precio * cantidad + isv;

        System.out.println("Nombre del producto es: " + nombre);
        System.out.println("Precio del producto es: " + precio);
        System.out.println("Cantidad del producto es: " + cantidad);

        System.out.println("El subtotal es: " + precio * cantidad);
        System.out.println("El impuesto es: " + isv);
        System.out.println("El total es: " + total);
    }
}