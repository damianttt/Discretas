import java.util.*;

public class Ruta {
    private List<String> estaciones;
    private double costo;
    private double tiempo;
    private int transbordos;
    private double caminata;

    public Ruta(List<String> estaciones, double costo,
                double tiempo, int transbordos, double caminata) {
        this.estaciones = estaciones;
        this.costo = costo;
        this.tiempo = tiempo;
        this.transbordos = transbordos;
        this.caminata = caminata;
    }

    public void mostrar() {
        System.out.println("\n=== RUTA RECOMENDADA ===");
        for (int i = 0; i < estaciones.size(); i++) {
            System.out.print(estaciones.get(i));
            if (i < estaciones.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.printf("%nCosto total: %.2f%n", costo);
        System.out.printf("Tiempo estimado: %.1f minutos%n", tiempo);
        System.out.println("Transbordos: " + transbordos);
        System.out.printf("Caminata: %.1f minutos%n", caminata);
    }
}
