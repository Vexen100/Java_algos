// общие проверки графа
final class GraphChecks {

    // запрет создания объекта проверок
    private GraphChecks() { }

    // проверка наличия графа
    static void requireGraph(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
    }

    // проверка индекса вершины
    static void requireVertex(Graph graph, int vertex) {
        requireGraph(graph);
        if (vertex < 0 || vertex >= graph.vertexCount()) {
            throw new IndexOutOfBoundsException("vertex out of range: " + vertex);
        }
    }

}
