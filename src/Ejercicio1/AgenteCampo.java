package Ejercicio1;

public class AgenteCampo extends MiembroAgencia{
    private RangoAgente rangoAgente;

    public AgenteCampo(String nombre, String apellido, double sueldoBase, RangoAgente rangoAgente) {
        super(nombre, apellido, sueldoBase);
        this.rangoAgente = rangoAgente;
    }

    public RangoAgente getRangoAgente() {
        return rangoAgente;
    }

    public void setRangoAgente(RangoAgente rangoAgente) {
        this.rangoAgente = rangoAgente;
    }

    @Override
    public double calcularPlusRiesgo() {
        return sueldoBase*0.20;
    }
}
