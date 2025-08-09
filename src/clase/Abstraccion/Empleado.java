package clase.Abstraccion;

public abstract class Empleado {
    private String nombre;

    public abstract void mostrar();
}

class Directivo extends Empleado {
    public void mostrar() {
        System.out.println("Directivo");
    }
}
