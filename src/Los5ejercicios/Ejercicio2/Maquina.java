package Los5ejercicios.Ejercicio2;

public class Maquina {
    protected String nombre;
    protected double consumo;
    protected double costo;

    public Maquina(String nombre, double consumo, double costo) {
        this.nombre = nombre;
        this.consumo = consumo;
        this.costo = costo;
    }

    public void descripcion() {
        System.out.println("Nombre producto: " + nombre);
        System.out.println("Costo producto: " + costo);
        System.out.println("Consumo: " + consumo);
    }
}