package Los5ejerciciosAbstraccion.Ejercicio2;

public class Computadora extends Maquina {
    private double rendimiento;

    public Computadora(String nombre, double consumo, double costo, double rendimiento) {
        super(nombre, consumo, costo);
        this.rendimiento = rendimiento;
    }

    @Override
    public void descripcion() {
        System.out.println("Nombre producto: " + nombre);
        System.out.println("Costo producto: " + costo);
        System.out.println("Consumo: " + consumo);
        System.out.println("Rendimiento: " + rendimiento);
    }
}