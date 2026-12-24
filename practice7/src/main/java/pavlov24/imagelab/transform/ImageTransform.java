package pavlov24.imagelab.transform;

import pavlov24.imagelab.model.ImageData;
import pavlov24.imagelab.model.SliderSpec;

import java.util.List;
import java.util.Map;

/** Преобразование изображения; интерфейс строит элементы управления по метаданным его параметров. */
public interface ImageTransform {
    // идентификатор преобразования
    String id();
    // название вкладки
    String title();
    // описание эффекта
    String description();
    // параметры для ползунков
    List<SliderSpec> parameters();
    // применение эффекта к изображению
    ImageData apply(ImageData source, Map<String, Double> values);
}
