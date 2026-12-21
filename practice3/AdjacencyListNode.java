// узел списка смежности
public class AdjacencyListNode {

    // номер соседней вершины
    private int to;
    // вес ребра
    private long weight;
    // следующее ребро в списке
    private AdjacencyListNode next;

    // создание ребра списка
    public AdjacencyListNode(int to, long weight, AdjacencyListNode next) {
        this.to = to;
        this.weight = weight;
        this.next = next;
    }

    // получение номера соседа
    public int getTo() {
        return to;
    }

    // изменение номера соседа
    public void setTo(int to) {
        this.to = to;
    }

    // получение веса ребра
    public long getWeight() {
        return weight;
    }

    // изменение веса ребра
    public void setWeight(long weight) {
        this.weight = weight;
    }

    // переход к следующему ребру
    public AdjacencyListNode getNext() {
        return next;
    }

    // изменение ссылки на ребро
    public void setNext(AdjacencyListNode next) {
        this.next = next;
    }
}
