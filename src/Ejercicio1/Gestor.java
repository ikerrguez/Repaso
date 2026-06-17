package Ejercicio1;

import java.util.ArrayList;
import java.util.Scanner;

public class Gestor {
    private static final double PRESUPUESTO_MISION=30000;
    private static ArrayList<MiembroAgencia> personal= new ArrayList<>();

    public static void contratarAgente() throws FondosInsuficientesException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime tu nombre");
        String nombreAgente = sc.nextLine();
        System.out.println("Dime tu apellido");
        String apellidoAgente = sc.nextLine();
        System.out.println("Dime tu sueldo base");
        double baseAgente = sc.nextDouble();
        sc.nextLine();
        System.out.println("Dime tu rango");
        String rangoAgente = sc.nextLine();
        AgenteCampo agente= new AgenteCampo(nombreAgente,apellidoAgente,baseAgente,RangoAgente.valueOf(rangoAgente.toUpperCase().trim()));

        double gastoActual=0;
        for (MiembroAgencia m: personal){
            gastoActual+= m.getSueldoBase();
        }
        if (gastoActual+baseAgente>PRESUPUESTO_MISION){
            throw new FondosInsuficientesException("Te pasas de pasta");
        }
        personal.add(agente);
        System.out.println("Agente creado con éxito");
    }

    public static void darDeBajaMiembro(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el nombre que quieres eliminar");
        String nombreEliminar= sc.nextLine();

        if  (personal.contains(nombreEliminar)){
            personal.remove(nombreEliminar);
        }else{
            throw new AgenteInexistenteException("El nombre que quieres eliminar no esta");
        }
    }

    public static void informarOperaciones(){
        double sueldoTotal= 0;
        for (MiembroAgencia miembro: personal){
            double sueldoConPlus =miembro.getSueldoBase()+miembro.calcularPlusRiesgo();
            sueldoTotal+=sueldoConPlus;

            System.out.println(miembro.getNombre() + sueldoConPlus);
        }
        System.out.println(sueldoTotal);


    }


}
