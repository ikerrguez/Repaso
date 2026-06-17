package Ejercicio3;

public class Operario extends Tripulante{
    private String tarea;

    public Operario(String nombre, double salarioBase, String tarea) {
        super(nombre, salarioBase);
        this.tarea = tarea;
    }

    public String getTarea() {
        return tarea;
    }

    public void setTarea(String tarea) {
        this.tarea = tarea;
    }


    @Override
    public double calcularPlusSalarial() {
        return 250;
    }
}
