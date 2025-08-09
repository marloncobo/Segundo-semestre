package Los5ejerciciosAbstraccion.Ejercicio4;

public abstract class Alimento {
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

    public abstract double valorNutricional();

    public abstract void descripcion();
}