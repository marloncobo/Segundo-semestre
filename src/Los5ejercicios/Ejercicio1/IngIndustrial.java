package Los5ejercicios.Ejercicio1;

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
        super.mostrarInfo();
        System.out.println("Nivel de gestión: " + gestion);
    }
}