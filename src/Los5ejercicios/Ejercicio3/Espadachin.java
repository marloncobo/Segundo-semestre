package Los5ejercicios.Ejercicio3;

public class Espadachin extends Personaje {
    private int habilidadEspada;

    public Espadachin(String nombre, int vida, double velocidad, int damage, int habilidadEspada) {
        super(nombre, vida, velocidad, damage);
        this.habilidadEspada = habilidadEspada;
    }

    @Override
    public void descripcion() {
        super.descripcion();
        System.out.println("Habilidad con la espada: " + habilidadEspada);
    }
}