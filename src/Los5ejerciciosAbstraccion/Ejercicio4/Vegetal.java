package Los5ejerciciosAbstraccion.Ejercicio4;

public class Vegetal extends Alimento {
    private double fibra;

    public Vegetal(String nombre, double proteinas, String textura, double vitaminas, double fibra) {
        super(nombre, proteinas, textura, vitaminas);
        this.fibra = fibra;
    }

    public double valorNutricional() {return proteinas + vitaminas;}

    @Override
    public void descripcion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Fuerza +2");
        System.out.println("Curación +2");
        System.out.println("Valor nutricional: " + valorNutricional());
    }
}