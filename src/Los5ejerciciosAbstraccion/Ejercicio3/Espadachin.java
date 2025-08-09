package Los5ejerciciosAbstraccion.Ejercicio3;

public class Espadachin extends Personaje {
    private int habilidadEspada;

    public Espadachin(String nombre, int vida, double velocidad, int damage, int habilidadEspada) {
        super(nombre, vida, velocidad, damage);
        this.habilidadEspada = habilidadEspada;
    }

    @Override
    public void descripcion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Vida: " + vida);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Damage: " + damage);
        System.out.println("Habilidad con la espada: " + habilidadEspada);
        System.out.println("Daño total: " + dano());
    }
    public int dano() {
        return damage + habilidadEspada;
    }
}