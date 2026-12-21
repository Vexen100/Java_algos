import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// результат алгоритма дейкстры
public final class DijkstraResult {
    // признак недостижимой вершины
    public static final long UNREACHABLE = -1;

    // начальная вершина
    private final int source;
    // кратчайшие расстояния от старта
    private final long[] distances;
    // предшественники на пути
    private final int[] parents;

    // защита данных от изменений
    DijkstraResult(int source, long[] distances, int[] parents) {
        this.source = source;
        this.distances = distances.clone();
        this.parents = parents.clone();
    }

    // получение начальной вершины
    public int source() { return source; }
    // получение числа вершин
    public int vertexCount() { return distances.length; }
    // получение расстояния до вершины
    public long distanceTo(int vertex) { checkVertex(vertex); return distances[vertex]; }
    // получение предшественника для пути
    public int parentOf(int vertex) { checkVertex(vertex); return parents[vertex]; }
    // проверка достижимости вершины
    public boolean isReachable(int vertex) { return distanceTo(vertex) != UNREACHABLE; }
    // копия расстояний для вывода
    public long[] distances() { return distances.clone(); }
    // копия предшественников для восстановления пути
    public int[] parents() { return parents.clone(); }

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
