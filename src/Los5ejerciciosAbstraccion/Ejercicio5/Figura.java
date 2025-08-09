package Los5ejerciciosAbstraccion.Ejercicio5;

public abstract class Figura {
        protected String nombre;

        public Figura(String nombre) {
            this.nombre = nombre;
        }

        public abstract double area();
        public  abstract double perimetro();
}