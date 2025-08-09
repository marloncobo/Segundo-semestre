package Los5ejercicios.Ejercicio5;

public class Circulo extends Figura{
    public double radio;
    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double area() {
        return 3.1416*radio*radio;
    }
}
