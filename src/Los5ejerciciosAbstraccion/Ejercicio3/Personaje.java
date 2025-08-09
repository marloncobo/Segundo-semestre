package Los5ejerciciosAbstraccion.Ejercicio3;

public abstract class Personaje {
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

    public abstract void descripcion();
    public abstract int dano();
}