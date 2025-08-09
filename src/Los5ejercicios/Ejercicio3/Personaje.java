package Los5ejercicios.Ejercicio3;

public class Personaje {
    protected String nombre;
    protected int vida;
    protected double velocidad;
    protected int damage;

    public Personaje(String nombre, int vida, double velocidad, int damage) {
        this.nombre = nombre;
        this.vida = vida;
        this.velocidad = velocidad;
        this.damage = damage;
    }

    public void descripcion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Vida: " + vida);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Damage: " + damage);
    }
}