import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// результат поиска в ширину
public final class BFSResult {
    // начальная вершина
    private final int source;
    // расстояния от старта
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

    // получение начальной вершины
    public int source() { return source; }
    // получение числа вершин
    public int vertexCount() { return distances.length; }
    // получение расстояния до вершины
    public int distanceTo(int vertex) {
        checkVertex(vertex);
        return distances[vertex];
    }
    // получение предшественника для пути
    public int parentOf(int vertex) {
        checkVertex(vertex);
        return parents[vertex];
    }
    // проверка достижимости вершины
    public boolean isReachable(int vertex) { return distanceTo(vertex) >= 0; }
    // копия расстояний для вывода
    public int[] distances() { return distances.clone(); }
    // копия предшественников для восстановления пути
    public int[] parents() { return parents.clone(); }
    // получение числа вершин по слоям
    public List<Integer> layers() { return layers; }

    // восстановление пути, пустой список если пути нет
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
