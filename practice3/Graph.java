// общий интерфейс графа
public interface Graph {

    int vertexCount();
    boolean isDirected();
    // добавление взвешенного ребра
    void addEdge(int from, int to, long weight);
    // проверка наличия ребра
    boolean containsEdge(int from, int to);
    // обход исходящих рёбер
    void forEachOutgoing(int from, EdgeConsumer consumer);

}
