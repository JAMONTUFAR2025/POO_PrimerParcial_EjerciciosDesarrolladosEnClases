import javax.swing.*;

public class Main
{
    public static void main(String[] args)
    {
        // Calificaciones A-F
        String letra = JOptionPane.showInputDialog("Ingrese su calificacion con una letra.");

        letra = letra.toUpperCase();

        switch (letra)
        {
            case "A":
                JOptionPane.showMessageDialog(null, "Sobresaliente.");
                break;
            case "B":
                JOptionPane.showMessageDialog(null, "Bueno.");
                break;
            case "C":
                JOptionPane.showMessageDialog(null, "Regular.");
                break;
            case "D":
                JOptionPane.showMessageDialog(null, "Deficiente.");
                break;
            case "E":
                JOptionPane.showMessageDialog(null, "Insatisfactorio.");
                break;
            case "F":
                JOptionPane.showMessageDialog(null, "Reprobado.");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opcion no valida.");
        }

    }
}
