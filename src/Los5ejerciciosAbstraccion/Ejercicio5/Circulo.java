package Los5ejerciciosAbstraccion.Ejercicio5;

public class Circulo extends Figura {
    public double radio;
    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double area() {
        return 3.1416*radio*radio;
    }
    @Override
    public double perimetro() { return 2*3.1416*radio; }
}
