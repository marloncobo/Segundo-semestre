package Los5ejercicios.Ejercicio2;

public class Licuadora extends Maquina {
    private int velocidadHaspas;

    public Licuadora(String nombre, double consumo, double costo, int velocidadHaspas) {
        super(nombre, consumo, costo);
        this.velocidadHaspas = velocidadHaspas;
    }

    @Override
    public void descripcion() {
        super.descripcion();
        System.out.println("Velocidad: " + velocidadHaspas);
    }
}