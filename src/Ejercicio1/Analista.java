package Ejercicio1;

public class Analista extends MiembroAgencia{
    private String departamento;

    public Analista(String nombre, String apellido, double sueldoBase, String departamento) {
        super(nombre, apellido, sueldoBase);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public double calcularPlusRiesgo() {
        return 300;
    }
}
