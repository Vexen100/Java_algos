import java.util.List;

public record TopologicalSortResult(List<Integer> order, boolean acyclic) {
    public TopologicalSortResult {
        order = List.copyOf(order);
    }
}
