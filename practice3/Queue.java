// очередь на связном списке
public class Queue {

    // начало и конец очереди
    private Node head;
    private Node tail;

    boolean isEmpty() {
        return head == null;
    }

    // добавление в конец
    void enqueue(int val) {
        Node node = new Node(val, null);
        // пустая очередь
        if (tail == null) {
            head = node;
        } else {
            tail.setNext(node);
        }
        tail = node;
    }

    // извлечение из начала
    int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("queue is empty");
        }

        int result = head.getValue();
        head = head.getNext();
        // извлечён последний элемент
        if (head == null) {
            tail = null;
        }
        return result;
    }

}
