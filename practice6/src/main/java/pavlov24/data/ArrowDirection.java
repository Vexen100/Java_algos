package pavlov24.data;

/** Классы, в порядке выходов нейросети и столбцов CSV. */
public enum ArrowDirection {
    UP(0, "Вверх", 0.0, -1.0),
    RIGHT(1, "Вправо", 1.0, 0.0),
    DOWN(2, "Вниз", 0.0, 1.0),
    LEFT(3, "Влево", -1.0, 0.0);

    private final int index;
    private final String russianName;
    private final double dx;
    private final double dy;

    ArrowDirection(int index, String russianName, double dx, double dy) {
        this.index = index;
        this.russianName = russianName;
        this.dx = dx;
        this.dy = dy;
    }

    // индекс выхода сети
    public int index() { return index; }
    // название направления для интерфейса
    public String russianName() { return russianName; }
    public double dx() { return dx; }
    public double dy() { return dy; }

    // получение направления по номеру класса
    public static ArrowDirection fromIndex(int index) {
        for (ArrowDirection direction : values()) {
            if (direction.index == index) return direction;
        }
        throw new IllegalArgumentException("Нет класса направления с индексом " + index);
    }
}
