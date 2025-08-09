package Los5ejerciciosAbstraccion.Ejercicio5;

public class Main {
    public static void main(String[] args) {
        Cuadrado cuadrado = new Cuadrado("cuadrado", 3);
        System.out.println("Area: " + cuadrado.area() + "\nPerimetro: " + cuadrado.perimetro());
        Circulo circulo = new Circulo("circulo", 4);
        System.out.println("Area: " + circulo.area() +  "\nPerimetro: " + circulo.perimetro());
    }
}
