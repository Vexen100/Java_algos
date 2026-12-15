public interface Graph {
    int vertexCount();
    boolean isDirected();
    void addEdge(int from, int to, long weight);
    void forEachOutgoing(int from, EdgeConsumer consumer);

    @FunctionalInterface
    interface EdgeConsumer {
        void accept(int to, long weight);
    }
}
