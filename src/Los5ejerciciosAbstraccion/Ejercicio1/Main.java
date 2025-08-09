package Los5ejerciciosAbstraccion.Ejercicio1;

public class Main {
    public static void main(String[] args) {
        IngSoftware ingSoftware = new IngSoftware("Pedro", 10000, 100, 100, 100);
        ingSoftware.mostrarInfo();
        IngIndustrial ingIndustrial = new IngIndustrial("Samuel", 8000, 80, 90, 100);
        ingIndustrial.mostrarInfo();
    }
}
