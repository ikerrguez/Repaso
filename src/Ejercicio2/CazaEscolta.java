package Ejercicio2;

public class CazaEscolta extends Vehiculo{
    private String armamentoProfesional;

    public CazaEscolta(String matricula, double consumoBase, String armamentoProfesional) {
        super(matricula, consumoBase);
        this.armamentoProfesional = armamentoProfesional;
    }

    public String getArmamentoProfesional() {
        return armamentoProfesional;
    }

    public void setArmamentoProfesional(String armamentoProfesional) {
        this.armamentoProfesional = armamentoProfesional;
    }

    @Override
    public double calcularConsumoAdicional() {
        return 50;
    }
}
