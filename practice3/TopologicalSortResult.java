import java.util.List;

// order — порядок сборки, acyclic — отсутствие цикла
public record TopologicalSortResult(List<Integer> order, boolean acyclic) {
    // неизменяемый список вершин
    public TopologicalSortResult {
        order = List.copyOf(order);
    }
}
