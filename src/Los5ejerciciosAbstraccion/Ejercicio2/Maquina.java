package Los5ejerciciosAbstraccion.Ejercicio2;

public abstract class Maquina {
    protected String nombre;
    protected double consumo;
    protected double costo;

    public Maquina(String nombre, double consumo, double costo) {
        this.nombre = nombre;
        this.consumo = consumo;
        this.costo = costo;
    }

    public abstract void descripcion();
}