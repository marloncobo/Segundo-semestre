package Los5ejerciciosAbstraccion.Ejercicio4;

public class Carne extends Alimento {
    private String coccion;

    public Carne(String nombre, double proteinas, String textura, double vitaminas, String coccion) {
        super(nombre, proteinas, textura, vitaminas);
        this.coccion = coccion;
    }

    public double valorNutricional() {return proteinas + vitaminas;}

    @Override
    public void descripcion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Resistencia +3");
        System.out.println("Curación +2");
        System.out.println("Valor nutricional: " + valorNutricional());
    }
}