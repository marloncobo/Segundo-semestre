package Los5ejerciciosAbstraccion.Ejercicio2;

public class Main {
    public static void main(String[] args) {
        Licuadora licuadora = new Licuadora("Licuadora", 0.5, 20000, 10);
        licuadora.descripcion();
        Computadora computadora = new Computadora("Computadora", 2.5, 20000, 10);
        computadora.descripcion();
    }
}