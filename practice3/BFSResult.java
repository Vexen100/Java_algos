import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// результат поиска в ширину
public final class BFSResult {
    private final int source;
    private final int[] distances;
    // предшественники в обходе
    private final int[] parents;
    // число вершин по слоям
    private final List<Integer> layers;

    // защита данных от изменений
    BFSResult(int source, int[] distances, int[] parents, List<Integer> layers) {
        this.source = source;
        this.distances = distances.clone();
        this.parents = parents.clone();
        this.layers = List.copyOf(layers);
    }

    public int source() { return source; }
    public int vertexCount() { return distances.length; }
    public int distanceTo(int vertex) {
        checkVertex(vertex);
        return distances[vertex];
    }
    public int parentOf(int vertex) {
        checkVertex(vertex);
        return parents[vertex];
    }
    public boolean isReachable(int vertex) { return distanceTo(vertex) >= 0; }
    // копии массивов результата
    public int[] distances() { return distances.clone(); }
    public int[] parents() { return parents.clone(); }
    public List<Integer> layers() { return layers; }

    // восстановление пути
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
