import clases.Operaciones;


public class Main {

    public static float suma(float a, float b)
    {
        return a + b;
    }

    public static float resta(float a, float b)
    {
        return a - b;
    }

    public static float multiplicacion(float a, float b)
    {
        return a * b;
    }

    public static float division(float a, float b)
    {
        return a / b;
    }

    public static void mensaje(String msg)
    {
        System.out.println(msg);
    }

    public static void main(String[] args)
    {
        System.out.println(suma(2, 5));
        System.out.println(resta(2, 5));
        System.out.println(multiplicacion(2, 5));
        System.out.println(division(2, 5));

        mensaje("Ramos necesito que veas esto.");

        Operaciones op = new Operaciones();

        op.mensaje("Mil disculpas Ramos...");
    }
}
