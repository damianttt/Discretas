import java.util.*;

public class Grafo {
    private Map<String, List<Arista>> adyacencia;

    public Grafo() {
        adyacencia = new HashMap<>();
    }

    public void agregarEstacion(String estacion) {
        adyacencia.putIfAbsent(estacion, new ArrayList<>());
    }

    public void agregarConexion(String origen, String destino,
                                 double tiempo, int transbordos, double caminata) {
        agregarEstacion(origen);
        agregarEstacion(destino);

        adyacencia.get(origen).add(
            new Arista(destino, tiempo, transbordos, caminata)
        );
    }

    public Set<String> getEstaciones() {
        return adyacencia.keySet();
    }

    public List<Arista> getVecinos(String estacion) {
        return adyacencia.getOrDefault(estacion, new ArrayList<>());
    }

    public void mostrarGrafo() {
        System.out.println("\n=== CONEXIONES DEL SISTEMA ===");
        for (String estacion : adyacencia.keySet()) {
            System.out.println("\n" + estacion + ":");
            for (Arista arista : adyacencia.get(estacion)) {
                System.out.printf("  -> %s | tiempo: %.1f min | transbordos: %d | caminata: %.1f min%n",
                        arista.getDestino(),
                        arista.getTiempo(),
                        arista.getTransbordos(),
                        arista.getCaminata());
            }
        }
    }

    public void bfs(String inicio) {
        if (!adyacencia.containsKey(inicio)) {
            System.out.println("La estación no existe.");
            return;
        }

        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();
        cola.add(inicio);
        visitados.add(inicio);

        System.out.println("\n=== BFS DESDE " + inicio + " ===");

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            System.out.print(actual + " ");

            for (Arista arista : getVecinos(actual)) {
                if (!visitados.contains(arista.getDestino())) {
                    visitados.add(arista.getDestino());
                    cola.add(arista.getDestino());
                }
            }
        }
        System.out.println();
    }

    public void dfs(String inicio) {
        if (!adyacencia.containsKey(inicio)) {
            System.out.println("La estación no existe.");
            return;
        }

        Set<String> visitados = new HashSet<>();
        System.out.println("\n=== DFS DESDE " + inicio + " ===");
        dfsRecursivo(inicio, visitados);
        System.out.println();
    }

    private void dfsRecursivo(String actual, Set<String> visitados) {
        visitados.add(actual);
        System.out.print(actual + " ");

        for (Arista arista : getVecinos(actual)) {
            if (!visitados.contains(arista.getDestino())) {
                dfsRecursivo(arista.getDestino(), visitados);
            }
        }
    }
}
