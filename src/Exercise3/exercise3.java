package Exercise3;

public class exercise3 {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> list = new CircularlyLinkedList<>();

        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.addFirst(4);
        list.addFirst(5);
        list.addFirst(6);

        System.out.println("Circularly Linked List: ");
        System.out.println(list);

        CircularlyLinkedList<Integer> clone = list.clone();

        System.out.println("Cloned List: ");
        System.out.println(clone);
    }
}

class CircularlyLinkedList<E> {
    public static class Node<E> {
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() {
            return element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next = n;
        }
    }

    private Node<E> tail = null;
    private int size = 0;

    public void rotate() {
        if (tail != null) {
            tail = tail.getNext();
        }
    }

    public void addFirst(E e) {
        if (size == 0) {
            tail = new Node<>(e, null);
            tail.setNext(tail);
        }

        else {
            Node<E> newest = new Node<>(e, tail.getNext());
            tail.setNext(newest);
        }

        size++;
    }

    public void addLast(E e) {
        addFirst(e);
        tail = tail.getNext();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> p = tail.getNext();

        do {
            sb.append(p.getElement());
            p = p.getNext();
            if (p != tail.getNext()) {
                sb.append(", ");
            }
        }

        while (p != tail.getNext());

        sb.append("]");
        return sb.toString();
    }

    //Cloning
    public CircularlyLinkedList<E> clone() {
        //Creates a copy
        CircularlyLinkedList<E> copy = new CircularlyLinkedList<>();

        //Sets at end of list
        Node<E> p = tail.getNext();

        //Fills copy by adding elements until it loops to tail.getNext() again
        do {
            copy.addLast(p.getElement());
            p = p.getNext();
        }

        while (p != tail.getNext());

        return copy;
    }
}
