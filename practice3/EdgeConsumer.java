// действие над исходящим ребром
@FunctionalInterface
public interface EdgeConsumer {

    void accept(int to, long weight);

}
