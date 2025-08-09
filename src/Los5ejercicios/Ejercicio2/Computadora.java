package Los5ejercicios.Ejercicio2;

public class Computadora extends Maquina {
    private double rendimiento;

    public Computadora(String nombre, double consumo, double costo, double rendimiento) {
        super(nombre, consumo, costo);
        this.rendimiento = rendimiento;
    }

    @Override
    public void descripcion() {
        super.descripcion();
        System.out.println("Rendimiento: " + rendimiento);
    }
}