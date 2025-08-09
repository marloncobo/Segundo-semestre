package Los5ejercicios.Ejercicio1;

public class Ingeniero {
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

    public double promedioHabilidades() {
        return (fisica + matematica) / 2;
    }

    public void mostrarInfo() {
        System.out.println("Ingeniero: " + nombre);
        System.out.println("Sueldo: $" + sueldo);
        System.out.println("Promedio de habilidades técnicas: " + promedioHabilidades());
    }
}