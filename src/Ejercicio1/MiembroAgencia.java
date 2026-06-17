package Ejercicio1;

public abstract class MiembroAgencia implements Peligrosidad {
    protected String nombre;
    protected String apellido;
    protected double sueldoBase;

    public MiembroAgencia(String nombre,String apellido, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }
}
