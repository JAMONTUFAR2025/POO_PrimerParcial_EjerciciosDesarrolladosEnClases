package ecuaciones;

import javax.swing.*;

public class CaidaLibre
{
    final float G = 9.8f;

    public void velocidadFinal(float v0, float t)
    {
        float vf = v0 + G * t;
        JOptionPane.showMessageDialog(null, "La velocidad final es: " + vf + " metros.");
    }

    public void altura(float y0, float v0, float t)
    {
        float y = y0 + v0 * t + 0.5f * G * t * t;
        JOptionPane.showMessageDialog(null, "La altura es: " + y + " metros.");
    }
}
