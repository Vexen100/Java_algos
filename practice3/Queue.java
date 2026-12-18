public class Queue {

    private Node head;
    private Node tail;

    boolean isEmpty() {
        return head == null;
    }

    // добавление в конец
    void enqueue(int val) {
        Node node = new Node(val, null);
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
        if (head == null) {
            tail = null;
        }
        return result;
    }

}
