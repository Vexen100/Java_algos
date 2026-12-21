import java.util.function.Consumer;

// граф с перебором всех рёбер
public interface EdgeGraph extends Graph {

    // действие для каждого ребра
    void forEachEdge(Consumer<WeightedEdge> consumer);

}
