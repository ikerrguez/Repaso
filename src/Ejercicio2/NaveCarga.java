package Ejercicio2;

public class NaveCarga extends Vehiculo{
    private TipoCarga tipoCarga;

    public NaveCarga(String matricula, double consumoBase, TipoCarga tipoCarga) {
        super(matricula, consumoBase);
        this.tipoCarga = tipoCarga;
    }

    public TipoCarga getTipoCarga() {
        return tipoCarga;
    }

    public void setTipoCarga(TipoCarga tipoCarga) {
        this.tipoCarga = tipoCarga;
    }


    @Override
    public double calcularConsumoAdicional() {
        return consumoBase*0.15;
    }
}
