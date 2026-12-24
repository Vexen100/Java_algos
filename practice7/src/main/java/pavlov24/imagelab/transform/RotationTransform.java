package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;

import java.util.Map;

/** Поворачивает изображение вокруг центра обратным преобразованием координат. */
public final class RotationTransform extends AbstractImageTransform {
    // настройка угла поворота
    public RotationTransform() {
        super("rotation", "Поворот",
                "Обратное преобразование координат вокруг центра; билинейная интерполяция заполняет промежуточные позиции.",
                slider("angle", "Угол поворота", -180, 180, 1, 0));
    }

    // поворот вокруг центра изображения
    @Override public ImageData apply(ImageData source, Map<String, Double> parameters) {
        double angle = Math.toRadians(parameters.get("angle"));
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        // убираем погрешность при прямых углах
        if (Math.abs(cos) < 1e-12) cos = 0.0;
        if (Math.abs(sin) < 1e-12) sin = 0.0;

        // центр изображения
        double cx = (source.width() - 1) / 2.0;
        double cy = (source.height() - 1) / 2.0;
        ImageData result = ImageMatrices.newRgbImage(source.width(), source.height());

        for (int y = 0; y < result.height(); y++) {
            for (int x = 0; x < result.width(); x++) {
                // обратный поворот к исходным координатам
                double dx = x - cx;
                double dy = y - cy;
                double sourceX = cx + cos * dx + sin * dy;
                double sourceY = cy - sin * dx + cos * dy;
                result.setArgb(x, y, ImageMatrices.bilinear(source, sourceX, sourceY));
            }
        }
        return result;
    }
}
