package pavlov24.data;

import java.util.Arrays;

/** Одно изображение 16x16 и его правильный класс. */
public final class ArrowSample {
    public static final int SIDE = 16;
    public static final int PIXEL_COUNT = SIDE * SIDE;

    private final double[] pixels;
    private final ArrowDirection direction;

    // создание примера из пикселей и направления
    public ArrowSample(double[] pixels, ArrowDirection direction) {
        if (pixels.length != PIXEL_COUNT) {
            throw new IllegalArgumentException("Ожидалось 256 пикселей, получено " + pixels.length);
        }
        this.pixels = pixels.clone();
        this.direction = direction;
    }

    // копия пикселей для сети
    public double[] pixels() { return pixels.clone(); }
    // правильный класс примера
    public ArrowDirection direction() { return direction; }

    @Override
    public String toString() {
        return direction + " " + Arrays.toString(pixels);
    }
}
