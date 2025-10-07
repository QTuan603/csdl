package linked_list;

public class Linkedlist<T> {
    private Node<T> head;

    public Linkedlist() {
        this.head = null;
    }

    public void traverse() {
        Node<T> tmp = head;
    while (tmp != null) {
        System.out.println(tmp.getData());
        tmp = tmp.getNext();
    }
    }

    public void addFirst(T item) {
        Node<T> newNode = new Node<>();
        newNode.setData(item);
        newNode.setNext(this.head);
        this.head = newNode;
    }

    public void addLast(T item) {
        if (head == null) {
            addFirst(item);
        } else {
            Node<T> newNode = new Node<>(item, null);
            Node<T> tmp = head;
            while (tmp.getNext() != null) {
                tmp = tmp.getNext();
            }
            tmp.setNext(newNode);
        }
    }

    public void insertAfter(T key, T toInsert) {
        Node<T> newNode = new Node<>();
        newNode.setData(toInsert);
        Node<T> tmp = head;
        while (tmp != null && !tmp.getData().equals(key)) {
            tmp = tmp.getNext();
        }
        if (tmp != null) {
            newNode.setNext(tmp.getNext());
            tmp.setNext(newNode);
        }
    }

    public void remove(T key) {
        if (head == null)
            throw new RuntimeException("cannot delete");

        if (head.getData().equals(key)) {
            this.head = head.getNext();
            return;
        }

        Node<T> prev = null;
        Node<T> cur = head;

        while (cur != null && !cur.getData().equals(key)) {
            prev = cur;
            cur = cur.getNext();
        }

        if (cur == null)
            throw new RuntimeException("cannot delete");

        prev.setNext(cur.getNext());
    }

    public boolean findItem(T item) {
        Node<T> tmp = head;
        while (tmp != null) {
            if (tmp.getData().equals(item))
                return true;
            tmp = tmp.getNext();
        }
        return false;
    }

    public Node<T> getHead() {
        return head;
    }

    public void setHead(Node<T> head) {
        this.head = head;
    }
}