package Ejercicio2;

public abstract class Vehiculo implements Consumible{
    protected String matricula;
    protected double consumoBase;

    public Vehiculo(String matricula, double consumoBase) {
        this.matricula = matricula;
        this.consumoBase = consumoBase;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getConsumoBase() {
        return consumoBase;
    }

    public void setConsumoBase(double consumoBase) {
        this.consumoBase = consumoBase;
    }
}
