package ecuaciones;

import javax.swing.*;

public class CaidaLibre2
{
    public void velocidadFinal(double v0, double t)
    {
        JOptionPane.showMessageDialog(null, "Vf = " + (v0 + 9.8 * t));
    }

    public void posicionFinal(double y0, double v0, double t)
    {
        JOptionPane.showMessageDialog(null, "Y = " + (y0 + v0 * t + (1/2) * 9.8 * t * t));
        JOptionPane.showMessageDialog(null, "Y = " + (y0 + v0 * t + (1/2) * 9.8 * Math.pow(t, 2)));
    }
}
