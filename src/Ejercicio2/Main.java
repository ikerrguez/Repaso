package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- Registro de Vehículos ---");
            GestorFlota.registrarNave();
            GestorFlota.registrarCaza();

            System.out.println("\n--- Reporte de Flota ---");
            GestorFlota.verReporteConsumoTotal();

            System.out.println("\n--- Retirar Vehículo ---");
            GestorFlota.retirarVehiculoDeFlota();

        } catch (CombustibleExcedidoException e) {
            System.err.println("Error de combustible: " + e.getMessage());
        } catch (VehiculoNoEncontradoException e) {
            System.err.println("Error de búsqueda: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error: Tipo de carga no válido.");
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
        } finally {
            System.out.println("\n--- Estado Final de la Flota ---");
            GestorFlota.verReporteConsumoTotal();
        }


    }
}
