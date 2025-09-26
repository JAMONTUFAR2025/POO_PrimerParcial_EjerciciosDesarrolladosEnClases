import ecuaciones.*;

class Main
{

    public static void main(String[] args) {
        CaidaLibre ec = new CaidaLibre();

        ec.velocidadFinal(0, 6);
        ec.altura(0, 0, 6);

        CaidaLibre2 ec2 = new CaidaLibre2();

        ec2.velocidadFinal(0, 6);
        ec2.posicionFinal(0,0, 6);
    }
}
