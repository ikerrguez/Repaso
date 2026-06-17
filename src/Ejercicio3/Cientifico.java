package Ejercicio3;

public class Cientifico extends Tripulante{
    private Especialidad especialidad;

    public Cientifico(String nombre, double salarioBase, Especialidad especialidad) {
        super(nombre, salarioBase);
        this.especialidad = especialidad;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }


    @Override
    public double calcularPlusSalarial() {
        return salarioBase*0.15;
    }
}
