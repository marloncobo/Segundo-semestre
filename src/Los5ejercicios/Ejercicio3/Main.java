package Los5ejercicios.Ejercicio3;

public class Main {
    public static void main(String[] args) {
        Mago mago = new Mago("Merlín", 100, 1.5, 30, 80);
        Espadachin espadachin = new Espadachin("Arturo", 120, 1.2, 40, 90);

        mago.descripcion();
        System.out.println();
        espadachin.descripcion();
    }
}