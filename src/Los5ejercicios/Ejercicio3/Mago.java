package Los5ejercicios.Ejercicio3;

public class Mago extends Personaje {
    private int magia;

    public Mago(String nombre, int vida, double velocidad, int damage, int magia) {
        super(nombre, vida, velocidad, damage);
        this.magia = magia;
    }

    @Override
    public void descripcion() {
        super.descripcion();
        System.out.println("Magia: " + magia);
    }
}