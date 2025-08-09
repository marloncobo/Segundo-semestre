package Los5ejercicios.Ejercicio4;

public class Alimento {
    protected String nombre;
    protected double proteinas;
    protected String textura;
    protected double vitaminas;

    public Alimento(String nombre, double proteinas, String textura, double vitaminas) {
        this.nombre = nombre;
        this.proteinas = proteinas;
        this.textura = textura;
        this.vitaminas = vitaminas;
    }

    public boolean esSaludable() {
        return proteinas > 5 && vitaminas > 3;
    }

    public double valorNutricional() {
        return proteinas + vitaminas;
    }

    public void descripcion() {
        System.out.println("Curación +2");
        System.out.println("Valor nutricional: " + valorNutricional());
    }
}