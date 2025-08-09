package Los5ejerciciosAbstraccion.Ejercicio4;

public class Main {
    public static void main(String[] args) {
        Vegetal zanahoria = new Vegetal("Zanahoria", 3.0, "Crujiente", 4.5, 2.0);
        Carne pollo = new Carne("Pollo Asado", 8.0, "Suave", 2.5, "Asado");

        zanahoria.descripcion();
        System.out.println("¿Es saludable? " + zanahoria.esSaludable());
        System.out.println();

        pollo.descripcion();
        System.out.println("¿Es saludable? " + pollo.esSaludable());
    }
}