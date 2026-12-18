import java.util.List;

public record MinimumSpanningForest(List<WeightedEdge> edges, long totalWeight, int componentCount) {
    public MinimumSpanningForest {
        edges = List.copyOf(edges);
    }

    public boolean isSpanningTree() {
        return componentCount == 1;
    }
}
