import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// результат алгоритма дейкстры
public final class DijkstraResult {
    // признак недостижимой вершины
    public static final long UNREACHABLE = -1;

    private final int source;
    private final long[] distances;
    // предшественники на пути
    private final int[] parents;

    // защита данных от изменений
    DijkstraResult(int source, long[] distances, int[] parents) {
        this.source = source;
        this.distances = distances.clone();
        this.parents = parents.clone();
    }

    public int source() { return source; }
    public int vertexCount() { return distances.length; }
    public long distanceTo(int vertex) { checkVertex(vertex); return distances[vertex]; }
    public int parentOf(int vertex) { checkVertex(vertex); return parents[vertex]; }
    public boolean isReachable(int vertex) { return distanceTo(vertex) != UNREACHABLE; }
    // копии массивов результата
    public long[] distances() { return distances.clone(); }
    public int[] parents() { return parents.clone(); }

    // восстановление кратчайшего пути
    public List<Integer> pathTo(int destination) {
        checkVertex(destination);
        if (!isReachable(destination)) return List.of();
        List<Integer> path = new ArrayList<>();
        // движение по предшественникам
        for (int at = destination; at != -1; at = parents[at]) path.add(at);
        // порядок от старта к цели
        Collections.reverse(path);
        return List.copyOf(path);
    }

    // проверка индекса вершины
    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= distances.length) {
            throw new IndexOutOfBoundsException("vertex out of range: " + vertex);
        }
    }
}
