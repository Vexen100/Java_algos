import java.util.List;

// порядок вершин и признак отсутствия цикла
public record TopologicalSortResult(List<Integer> order, boolean acyclic) {
    // неизменяемый список вершин
    public TopologicalSortResult {
        order = List.copyOf(order);
    }
}
