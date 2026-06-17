package Ejercicio3;

import java.util.ArrayList;
import java.util.Scanner;

public class GestorEstacion {
    private static final double PRESUPUESTO_MAXIMO_SALARIAL=12000;
    private static ArrayList<Tripulante> cientificosyoperarios= new ArrayList<>();

    public static void contratarCientifico(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Dime el nombre del cientifico");
        String nombreCientifico=sc.nextLine();
        System.out.println("Dime el salario base del cientifico");
        double salarioBaseCientifico=sc.nextDouble();
        sc.nextLine();
        System.out.println("Dime tu especialidad");
        String especialidadCientifico=sc.nextLine();
        Cientifico cientifico= new Cientifico(nombreCientifico,salarioBaseCientifico,Especialidad.valueOf(especialidadCientifico));

        double gastoActual = 0;
        for (Tripulante t : cientificosyoperarios) {
            gastoActual += t.getSalarioBase();
        }
        try {
            if (gastoActual + salarioBaseCientifico > PRESUPUESTO_MAXIMO_SALARIAL) {
                throw new PresupuestoExcedidoException("Error: La contratación de " + nombreCientifico + " excede el presupuesto máximo de " + PRESUPUESTO_MAXIMO_SALARIAL + "€.");
            }
            cientificosyoperarios.add(cientifico);
            System.out.println("Científico contratado con éxito.");
        } catch (PresupuestoExcedidoException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void despedirTripulante() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el nombre del trabajador que quieres despedir:");
        String nombreDespedir = sc.nextLine();

        boolean eliminado = cientificosyoperarios.removeIf(t -> t.getNombre().equalsIgnoreCase(nombreDespedir));

        if (!eliminado) {
            throw new TripulanteNoEncontradoException("El tripulante con nombre " + nombreDespedir + " no se encuentra en la estación.");
        } else {
            System.out.println("Tripulante " + nombreDespedir + " despedido con éxito.");
        }
    }

}
