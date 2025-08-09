package Los5ejerciciosAbstraccion.Ejercicio1;

public abstract class Ingeniero {
    protected String nombre;
    protected double sueldo;
    protected double fisica;
    protected double matematica;

    public Ingeniero(String nombre, double sueldo, double fisica, double matematica) {
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.fisica = fisica;
        this.matematica = matematica;
    }

    public abstract double promedioHabilidades();
    public abstract void mostrarInfo();
}