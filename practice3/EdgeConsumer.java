// действие над исходящим ребром
@FunctionalInterface
public interface EdgeConsumer {

    // обработка соседа и веса ребра
    void accept(int to, long weight);

}
