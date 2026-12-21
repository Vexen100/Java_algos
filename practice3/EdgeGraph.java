import java.util.function.Consumer;

// граф с перебором всех рёбер
public interface EdgeGraph extends Graph {

    // перебор каждого добавленного ребра один раз
    void forEachEdge(Consumer<WeightedEdge> consumer);

}
