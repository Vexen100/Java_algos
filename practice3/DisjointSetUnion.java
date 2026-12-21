// система непересекающихся множеств
public final class DisjointSetUnion {
    // родители элементов
    private final int[] parent;
    // ранги деревьев
    private final byte[] rank;
    // число отдельных компонент
    private int components;

    // создание отдельных множеств
    public DisjointSetUnion(int size) {
        if (size < 0) throw new IllegalArgumentException("size must be non-negative");
        parent = new int[size];
        rank = new byte[size];
        components = size;
        // каждая вершина в своей компоненте
        for (int i = 0; i < size; i++) parent[i] = i;
    }

    // поиск представителя компоненты
    public int find(int value) {
        check(value);
        // сжатие путей
        if (parent[value] != value) parent[value] = find(parent[value]);
        return parent[value];
    }

    // объединение компонент, false если они уже связаны
    public boolean union(int first, int second) {
        int rootFirst = find(first);
        int rootSecond = find(second);
        if (rootFirst == rootSecond) return false; // одна компонента
        // объединение по рангу
        if (rank[rootFirst] < rank[rootSecond]) {
            parent[rootFirst] = rootSecond;
        } else if (rank[rootFirst] > rank[rootSecond]) {
            parent[rootSecond] = rootFirst;
        } else {
            parent[rootSecond] = rootFirst;
            // увеличение ранга при равенстве
            rank[rootFirst]++;
        }
        // уменьшение числа компонент
        components--;
        return true;
    }

    // проверка принадлежности одной компоненте
    public boolean connected(int first, int second) { return find(first) == find(second); }
    // получение числа компонент
    public int componentCount() { return components; }

    // проверка индекса элемента
    private void check(int value) {
        if (value < 0 || value >= parent.length) {
            throw new IndexOutOfBoundsException("value out of range: " + value);
        }
    }
}
