package Los5ejerciciosAbstraccion.Ejercicio3;

public class Mago extends Personaje {
    private int magia;

    public Mago(String nombre, int vida, double velocidad, int damage, int magia) {
        super(nombre, vida, velocidad, damage);
        this.magia = magia;
    }

    @Override
    public void descripcion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Vida: " + vida);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Damage: " + damage);
        System.out.println("Magia: " + magia);
        System.out.println("Dano total: " + dano());
    }
    public int dano() {
        return magia+damage;
    }

}