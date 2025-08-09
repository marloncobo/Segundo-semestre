package Los5ejerciciosAbstraccion.Ejercicio5;

public class Cuadrado extends Figura {
    public int lados;

    public Cuadrado(String nombre, int lados) {
        super(nombre);
        this.lados = lados;
    }

    public double area(){
        return lados*lados;
    }
    public double perimetro(){ return 4*lados; }
}