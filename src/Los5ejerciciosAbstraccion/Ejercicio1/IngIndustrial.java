package Los5ejerciciosAbstraccion.Ejercicio1;

public class IngIndustrial extends Ingeniero {
    private double gestion;

    public IngIndustrial(String nombre, double sueldo, double fisica, double matematica, double gestion) {
        super(nombre, sueldo, fisica, matematica);
        this.gestion = gestion;
    }

    @Override
    public double promedioHabilidades() {
        return (fisica + matematica + gestion) / 3;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Ingeniero: " + this.nombre);
        System.out.println("Sueldo: $" + this.sueldo);
        System.out.println("Promedio de habilidades técnicas: " + this.promedioHabilidades());
        System.out.println("Nivel de gestión: " + gestion);
    }
}