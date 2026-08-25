import java.util.*;

public class Dijkstra {

    private static class Nodo {
        String estacion;
        double distancia;

        Nodo(String estacion, double distancia) {
            this.estacion = estacion;
            this.distancia = distancia;
        }
    }

    public static Ruta calcular(Grafo grafo, String origen, String destino,
                                double a, double b, double c) {

        if (!grafo.getEstaciones().contains(origen) ||
            !grafo.getEstaciones().contains(destino)) {
            return null;
        }

        Map<String, Double> distancias = new HashMap<>();
        Map<String, String> anteriores = new HashMap<>();

        for (String estacion : grafo.getEstaciones()) {
            distancias.put(estacion, Double.POSITIVE_INFINITY);
        }

        distancias.put(origen, 0.0);

        PriorityQueue<Nodo> cola = new PriorityQueue<>(
            Comparator.comparingDouble(n -> n.distancia)
        );

        cola.add(new Nodo(origen, 0));

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();

            if (actual.distancia > distancias.get(actual.estacion)) {
                continue;
            }

            if (actual.estacion.equals(destino)) {
                break;
            }

            for (Arista arista : grafo.getVecinos(actual.estacion)) {
                double nuevoCosto = actual.distancia
                        + arista.getCosto(a, b, c);

                if (nuevoCosto < distancias.get(arista.getDestino())) {
                    distancias.put(arista.getDestino(), nuevoCosto);
                    anteriores.put(arista.getDestino(), actual.estacion);
                    cola.add(new Nodo(arista.getDestino(), nuevoCosto));
                }
            }
        }

        if (Double.isInfinite(distancias.get(destino))) {
            return null;
        }

        List<String> camino = new ArrayList<>();
        String actual = destino;

        while (actual != null) {
            camino.add(actual);
            actual = anteriores.get(actual);
        }

        Collections.reverse(camino);

        // Para mantener el proyecto sencillo, se calculan los indicadores
        // recorriendo nuevamente el camino encontrado.
        double tiempo = 0;
        double caminata = 0;
        int transbordos = 0;

        for (int i = 0; i < camino.size() - 1; i++) {
            String desde = camino.get(i);
            String hasta = camino.get(i + 1);

            for (Arista arista : grafo.getVecinos(desde)) {
                if (arista.getDestino().equals(hasta)) {
                    tiempo += arista.getTiempo();
                    caminata += arista.getCaminata();
                    transbordos += arista.getTransbordos();
                    break;
                }
            }
        }

        return new Ruta(camino, distancias.get(destino),
                tiempo, transbordos, caminata);
    }
}
