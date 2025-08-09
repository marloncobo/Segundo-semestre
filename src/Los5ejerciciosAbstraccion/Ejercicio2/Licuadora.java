package Los5ejerciciosAbstraccion.Ejercicio2;

public class Licuadora extends Maquina {
    private int velocidadHaspas;

    public Licuadora(String nombre, double consumo, double costo, int velocidadHaspas) {
        super(nombre, consumo, costo);
        this.velocidadHaspas = velocidadHaspas;
    }

    @Override
    public void descripcion() {
        System.out.println("Nombre producto: " + nombre);
        System.out.println("Costo producto: " + costo);
        System.out.println("Consumo: " + consumo);
        System.out.println("Velocidad: " + velocidadHaspas);
    }
}