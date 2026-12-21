// элемент связной очереди
public class Node {

    // номер вершины в очереди
    private int value;
    // ссылка на следующий элемент
    private Node next;

    // создание элемента очереди
    public Node(int value, Node next) {
        this.value = value;
        this.next = next;
    }

    // получение номера вершины
    public int getValue() {
        return value;
    }

    // изменение номера вершины
    public void setValue(int value) {
        this.value = value;
    }

    // переход к следующему элементу
    public Node getNext() {
        return next;
    }

    // связывание элементов очереди
    public void setNext(Node next) {
        this.next = next;
    }
}
