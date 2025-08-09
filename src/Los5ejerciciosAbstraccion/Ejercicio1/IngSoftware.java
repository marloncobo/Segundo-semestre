package Los5ejerciciosAbstraccion.Ejercicio1;

public class IngSoftware extends Ingeniero {
    private double programacion;

    public IngSoftware(String nombre, double sueldo, double fisica, double matematica, double programacion) {
        super(nombre, sueldo, fisica, matematica);
        this.programacion = programacion;
    }

    @Override
    public double promedioHabilidades() {
        return (fisica + matematica + programacion) / 3;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Ingeniero: " + this.nombre);
        System.out.println("Sueldo: $" + this.sueldo);
        System.out.println("Promedio de habilidades técnicas: " + this.promedioHabilidades());
        System.out.println("Nivel de programación: " + programacion);
    }
}

