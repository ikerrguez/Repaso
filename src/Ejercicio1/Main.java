package Ejercicio1;

//hazme el main invocando a las unicas clases que tengo
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- Contratación de Agentes ---");
            Gestor.contratarAgente();

            System.out.println("\n--- Informe de Operaciones ---");
            Gestor.informarOperaciones();

            System.out.println("\n--- Baja de Miembro ---");
            Gestor.darDeBajaMiembro();

        } catch (FondosInsuficientesException e) {
            System.err.println("Error de presupuesto: " + e.getMessage());
        } catch (AgenteInexistenteException e) {
            System.err.println("Error de búsqueda: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error: Rango de agente no válido.");
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }
}

