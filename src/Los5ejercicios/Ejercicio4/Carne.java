package Los5ejercicios.Ejercicio4;

public class Carne extends Alimento {
    private String coccion;

    public Carne(String nombre, double proteinas, String textura, double vitaminas, String coccion) {
        super(nombre, proteinas, textura, vitaminas);
        this.coccion = coccion;
    }

    @Override
    public void descripcion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Resistencia +3");
        super.descripcion();
    }
}