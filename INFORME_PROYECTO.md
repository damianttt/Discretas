# INFORME - PROYECTO 01
## Planificador de rutas multicriterio para el transporte público

### 1. Introducción

El transporte público puede ofrecer varias alternativas para llegar desde
una estación de origen hasta una estación de destino. Sin embargo, la ruta
más rápida no siempre es la más conveniente. Una persona puede preferir
caminar menos o realizar menos transbordos.

Este proyecto propone un planificador sencillo que representa una red de
transporte mediante un grafo dirigido y ponderado. El sistema permite buscar
una ruta teniendo en cuenta simultáneamente tiempo, transbordos y caminata.

### 2. Problema

Moverse desde un barrio hasta la universidad puede admitir varias rutas.
Una ruta puede ser rápida, otra puede tener menos transbordos y otra puede
reducir la caminata. El sistema debe permitir cambiar la importancia de estos
criterios.

### 3. Objetivo general

Desarrollar en Java un planificador de rutas multicriterio basado en teoría
de grafos que encuentre una ruta de menor costo entre dos estaciones.

### 4. Objetivos específicos

- Representar las estaciones como vértices.
- Representar las conexiones como aristas dirigidas.
- Asignar tiempo, transbordos y caminata a cada conexión.
- Implementar Dijkstra sin utilizar una función de rutas de una librería.
- Implementar BFS y DFS para revisar la conectividad.
- Permitir modificar los pesos de los criterios.
- Mostrar al usuario la ruta encontrada y sus características.

### 5. Justificación

La teoría de grafos permite representar de manera clara una red de
transporte. El uso de un algoritmo como Dijkstra permite resolver el problema
de encontrar un camino de costo mínimo cuando los pesos son no negativos.

El proyecto también sirve para aplicar conceptos de estructuras de datos,
colas de prioridad, mapas, listas y recorridos de grafos en un problema
cercano a la vida cotidiana.

### 6. Modelo matemático

Se utiliza un grafo:

G = (V, E, w)

V = conjunto de estaciones.
E = conjunto de conexiones.
w = función de costo de las conexiones.

La función utilizada es:

w = a * tiempo + b * transbordos + c * caminata

Los pesos a, b y c permiten cambiar las preferencias del usuario.

Por ejemplo, si una persona quiere priorizar rapidez, puede aumentar a.
Si quiere evitar transbordos, puede aumentar b.

### 7. Diseño del programa

Arista.java:
Representa una conexión entre dos estaciones y almacena sus características.

Grafo.java:
Administra las estaciones y conexiones. También implementa BFS y DFS.

Dijkstra.java:
Calcula la ruta de menor costo usando una cola de prioridad.

Ruta.java:
Almacena y muestra la ruta encontrada.

Main.java:
Contiene el menú principal y los datos de prueba.

### 8. Datos de prueba

Se utilizaron estaciones ficticias:

- Portal Norte
- Calle 100
- Calle 72
- Calle 45
- Museo
- Centro
- Universidad

Las conexiones contienen valores académicos de ejemplo.

### 9. Pruebas

Prueba 1:
Origen: Portal Norte
Destino: Universidad

Prueba 2:
Origen: Calle 100
Destino: Universidad

Prueba 3:
Origen: Museo
Destino: Portal Norte

Prueba 4:
Origen: Universidad
Destino: Calle 100

Prueba 5:
Origen: Calle 45
Destino: Museo

Para cada prueba se recomienda registrar la ruta, costo, tiempo,
transbordos y caminata.

### 10. Interpretación

El algoritmo no busca necesariamente el menor tiempo. Busca el menor
costo calculado mediante los tres criterios.

Por esta razón, cambiar los pesos puede producir una ruta diferente.

### 11. Validación

La validación académica puede realizarse comparando las rutas obtenidas
manualmente con los resultados esperados para las conexiones de prueba.

En una versión posterior, se pueden usar 15 pares origen-destino reales y
comparar los resultados con una aplicación comercial.

### 12. Limitaciones

- Los datos incluidos son ficticios.
- No se incluye un mapa real.
- No se utilizan horarios dinámicos.
- No se considera tráfico en tiempo real.
- La penalización de transbordos se modela de forma sencilla.

### 13. Mejoras futuras

- Cargar directamente un archivo GTFS.
- Crear una interfaz gráfica.
- Mostrar las rutas sobre un mapa.
- Incorporar horarios.
- Agregar estaciones y rutas reales.
- Implementar A*.
- Analizar cambios de peso según la hora.

### 14. Conclusión

El proyecto demuestra cómo la teoría de grafos puede utilizarse para resolver
un problema práctico de transporte. Dijkstra permite encontrar rutas de
menor costo y los pesos permiten adaptar la solución a diferentes
preferencias.

Además, BFS y DFS permiten estudiar la conectividad de la red. El programa
es sencillo, pero puede ampliarse progresivamente hasta convertirse en una
aplicación de planificación de transporte más completa.
