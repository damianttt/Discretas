import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Grafo grafo = cargarDatos();

        Scanner scanner = new Scanner(System.in);

        double a = 1.0;  // peso del tiempo
        double b = 5.0;  // peso de cada transbordo
        double c = 1.0;  // peso de caminata

        int opcion;

        do {
            System.out.println("\n====================================");
            System.out.println(" PLANIFICADOR DE RUTAS MULTICRITERIO");
            System.out.println("====================================");
            System.out.println("1. Ver estaciones y conexiones");
            System.out.println("2. Buscar ruta óptima");
            System.out.println("3. Ejecutar BFS");
            System.out.println("4. Ejecutar DFS");
            System.out.println("5. Cambiar pesos de la ruta");
            System.out.println("6. Mostrar información del proyecto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    grafo.mostrarGrafo();
                    break;

                case 2:
                    System.out.print("Estación de origen: ");
                    String origen = scanner.nextLine();

                    System.out.print("Estación de destino: ");
                    String destino = scanner.nextLine();

                    Ruta ruta = Dijkstra.calcular(
                            grafo, origen, destino, a, b, c
                    );

                    if (ruta == null) {
                        System.out.println("No existe una ruta entre las estaciones.");
                    } else {
                        ruta.mostrar();
                    }
                    break;

                case 3:
                    System.out.print("Estación inicial para BFS: ");
                    grafo.bfs(scanner.nextLine());
                    break;

                case 4:
                    System.out.print("Estación inicial para DFS: ");
                    grafo.dfs(scanner.nextLine());
                    break;

                case 5:
                    System.out.print("Peso del tiempo: ");
                    a = scanner.nextDouble();

                    System.out.print("Peso de los transbordos: ");
                    b = scanner.nextDouble();

                    System.out.print("Peso de la caminata: ");
                    c = scanner.nextDouble();

                    System.out.println("Pesos actualizados correctamente.");
                    break;

                case 6:
                    System.out.println("\n=== INFORMACIÓN ===");
                    System.out.println("Proyecto: Planificador de rutas multicriterio");
                    System.out.println("Algoritmo principal: Dijkstra");
                    System.out.println("Algoritmos de apoyo: BFS y DFS");
                    System.out.println("Modelo: grafo dirigido y ponderado");
                    System.out.println("Costo = a*tiempo + b*transbordos + c*caminata");
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private static Grafo cargarDatos() {
        Grafo grafo = new Grafo();

        grafo.agregarConexion("Portal Norte", "Calle 100", 8, 0, 2);
        grafo.agregarConexion("Calle 100", "Calle 72", 7, 0, 1);
        grafo.agregarConexion("Calle 72", "Calle 45", 6, 1, 2);
        grafo.agregarConexion("Calle 45", "Universidad", 5, 0, 1);

        grafo.agregarConexion("Portal Norte", "Calle 72", 18, 1, 3);
        grafo.agregarConexion("Calle 72", "Museo", 7, 0, 1);
        grafo.agregarConexion("Museo", "Universidad", 8, 0, 2);

        grafo.agregarConexion("Calle 100", "Museo", 12, 1, 2);
        grafo.agregarConexion("Calle 45", "Centro", 5, 0, 1);
        grafo.agregarConexion("Centro", "Universidad", 6, 1, 2);

        // Conexiones de regreso para representar una red dirigida.
        grafo.agregarConexion("Universidad", "Calle 45", 5, 0, 1);
        grafo.agregarConexion("Calle 45", "Calle 72", 6, 1, 2);
        grafo.agregarConexion("Calle 72", "Calle 100", 7, 0, 1);
        grafo.agregarConexion("Calle 100", "Portal Norte", 8, 0, 2);

        grafo.agregarConexion("Universidad", "Museo", 8, 0, 2);
        grafo.agregarConexion("Museo", "Calle 72", 7, 0, 1);

        return grafo;
    }
}
