package Exercise2;

public class exercise2 {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        //Fills LinkedList
        SinglyLinkedList.Node<Integer> n1 = list.addLast(1);
        SinglyLinkedList.Node<Integer> n2 = list.addLast(2);
        SinglyLinkedList.Node<Integer> n3 = list.addLast(3);
        SinglyLinkedList.Node<Integer> n4 = list.addLast(4);
        SinglyLinkedList.Node<Integer> n5 = list.addLast(5);
        SinglyLinkedList.Node<Integer> n6 = list.addLast(6);

        System.out.println("List Before Swap: ");
        System.out.println(list);

        list.nodeSwap(n2, n5);

        System.out.println("List After Swap: ");
        System.out.println(list);

    }
}

class SinglyLinkedList<E> {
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

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;


    public Node<E> addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (head == null) {
            head = newest;
        }

        else {
            tail.setNext(newest);
        }

        tail = newest;
        size++;
        return newest;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> p = head;
        while (p != null) {
            sb.append(p.getElement());

            if (p.getNext() != null) {
                sb.append(", ");
            }

            p = p.getNext();
        }
        sb.append("]");
        return sb.toString();
    }

    public void nodeSwap(Node<E> node1, Node<E> node2) {
        if (node1 == node2 || node1 == null || node2 == null) {
            return;
        }

        Node<E> prev1 = null, prev2 = null, current = head;

        //Searches through the list until current finds node1, node2, or reaches the end
        while (current != null && (prev1 == null || prev2 == null)) {
            if (current.getNext() == node1) {
                prev1 = current;
            }

            if (current.getNext() == node2) {
                prev2 = current;
            }

            current = current.getNext();
        }

        //If Search failed return
        if (node1 != head && prev1 == null || node2 != head && prev2 == null) {
            return;
        }

        //Changes the other node to head if one is already head, if not set the node after the prev of the other
        if (node1 == head) {
            head = node2;
        }
        else prev1.setNext(node2);

        if (node2 == head) {
            head = node1;
        }
        else prev2.setNext(node1);

        //Swap the nodes after the swapping nodes
        Node<E> temp = node1.getNext();
        node1.setNext(node2.getNext());
        node2.setNext(temp);

        //Changes the node to tail if it is the final node
        if (node1.getNext() == null) {
            tail = node1;
        }

        if  (node2.getNext() == null) {
            tail = node2;
        }


    }
}
