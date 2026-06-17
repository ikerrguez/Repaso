package Ejercicio2;

import java.util.ArrayList;
import java.util.Scanner;

public class GestorFlota {
    private static final double CONSUMO_MAXIMO = 5000;
    private static ArrayList<Vehiculo> cazasynaves = new ArrayList<>();

    public static void registrarNave() throws CombustibleExcedidoException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la matricula");
        String matriculaNave = sc.nextLine();
        System.out.println("Dime el consumo");
        double consumoNave = sc.nextDouble();
        sc.nextLine();
        System.out.println("Dime el tipo de carga");
        String tipoCargaNave = sc.nextLine();

        NaveCarga nava = new NaveCarga(matriculaNave, consumoNave, TipoCarga.valueOf(tipoCargaNave.toUpperCase().trim()));
        double consumoTotalActual = 0;
        for (Vehiculo v : cazasynaves) {
            consumoTotalActual += v.getConsumoBase();
        }

        if (consumoTotalActual + nava.getConsumoBase() > CONSUMO_MAXIMO) {
            throw new CombustibleExcedidoException("No se puede registrar la nave. El consumo total (" + (consumoTotalActual + nava.getConsumoBase()) + ") excedería el límite de " + CONSUMO_MAXIMO);
        }
        cazasynaves.add(nava);
        System.out.println("Nave de carga registrada con éxito.");
    }

    public static void registrarCaza() throws CombustibleExcedidoException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la matricula");
        String matriculaCaza = sc.nextLine();
        System.out.println("Dime el consumo");
        double consumoCaza = sc.nextDouble();
        sc.nextLine();
        System.out.println("Dime tu armamento");
        String armamentoCaza = sc.nextLine();

        CazaEscolta caza = new CazaEscolta(matriculaCaza, consumoCaza, armamentoCaza);
        double consumoTotalActual = 0;
        for (Vehiculo v : cazasynaves) {
            consumoTotalActual += v.getConsumoBase();
        }

        if (consumoTotalActual + caza.getConsumoBase() > CONSUMO_MAXIMO) {
            throw new CombustibleExcedidoException("No se puede registrar la nave. El consumo total (" + (consumoTotalActual + caza.getConsumoBase()) + ") excedería el límite de " + CONSUMO_MAXIMO);
        }
        cazasynaves.add(caza);
        System.out.println("Caza registrado con éxito.");
    }

    public static void retirarVehiculoDeFlota() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la matricula");
        String matriculaElimanada = sc.nextLine();
        if (cazasynaves.contains(matriculaElimanada)) {
            cazasynaves.remove(matriculaElimanada);
        }
        throw new VehiculoNoEncontradoException("No se encontró " + matriculaElimanada);
    }

    public static void verReporteConsumoTotal(){
        double consumoTotal = 0;
        System.out.println("--- Reporte de Consumo de Flota ---");
        for (Vehiculo v : cazasynaves) {
            double consumoVehiculo = v.getConsumoBase() + v.calcularConsumoAdicional();
            consumoTotal += consumoVehiculo;
            System.out.println("Vehículo: " + v.getMatricula() +
                               " | Tipo: " + v.getClass().getSimpleName() +
                               " | Consumo Total: " + consumoVehiculo);
        }
        System.out.println("-----------------------------------");
        System.out.println("Consumo Total de la Flota: " + consumoTotal + " / " + CONSUMO_MAXIMO);

    }
}
