package pavlov24.core;

// направления движения в лабиринте
public enum Action {

    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);

    private final int dx;
    private final int dy;


    Action(int dx, int dy) {
        this.dy = dy;
        this.dx = dx;
    }

    // смещение по горизонтали
    public int dx() {
        return dx;
    }

    // смещение по вертикали
    public int dy() {
        return dy;
    }

}
