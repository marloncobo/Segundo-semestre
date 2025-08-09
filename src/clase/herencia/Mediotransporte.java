package clase.herencia;

public class Mediotransporte {
    private int codigo;
    protected String nombreMediotransporte;

    public Mediotransporte(int codigo, String nombreMediotransporte) {
        this.codigo = codigo;
        this.nombreMediotransporte = nombreMediotransporte;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombreMediotransporte() {
        return nombreMediotransporte;
    }

    public void setNombreMediotransporte(String nombreMediotransporte) {
        this.nombreMediotransporte = nombreMediotransporte;
    }

    final void mostrarMensaje(){
        System.out.println("mensaje desde el papá");
    }

    @Override
    public String toString() {
        return "Mediotransporte{" +
                "codigo=" + codigo +
                ", nombreMediotransporte='" + nombreMediotransporte + '\'' +
                '}';
    }
}
