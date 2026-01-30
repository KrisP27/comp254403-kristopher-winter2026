package Exercise1;

public class exercise1 {
    public static void main(String[] args) {

        //Creates DoublyLinkedLists L and M
        DoublyLinkedList<Integer> L = new DoublyLinkedList<Integer>();
        DoublyLinkedList<Integer> M = new DoublyLinkedList<Integer>();

        //Fills List L
        L.addFirst(3);
        L.addFirst(2);
        L.addFirst(1);

        //Fills List M
        M.addFirst(6);
        M.addFirst(5);
        M.addFirst(4);

        //Prints Lists Apart First
        System.out.println("DoublyLinkedList L: ");
        System.out.println(L.toString());
        System.out.println("DoublyLinkedList M: ");
        System.out.println(M.toString());

        //Concatenates Lists
        L.concatenate(M);

        //Prints Cocatenated Lists
        System.out.println("Concatenated M: ");
        System.out.println(M.toString());
        System.out.println("Concatenated L: ");
        System.out.println(L.toString());



    }
}

//List Class
class DoublyLinkedList<E> {
    private static class Node <E> {
        private E element;
        private Node<E> prev;
        private Node<E> next;

        //Node
        public Node(E e, Node<E> p, Node<E> n) {
            element = e;
            prev = p;
            next = n;
        }

        //Returns Node Element
        public E getElement() {
            return element;
        }

        //Returns Previous Node
        public Node<E> getPrev() {
            return prev;
        }

        //Returns Next Node
        public Node<E> getNext() {
            return next;
        }

        //Sets Previous Node
        public void setPrev(Node<E> p) {
            prev = p;
        }

        //Sets Next Node
        public void setNext(Node<E> n) {
            next = n;
        }
    }

    //Creates Node Header, Tail, and Size
    private Node<E> header;
    private Node<E> tail;
    private int size = 0;

    //Creates List
    public DoublyLinkedList() {
        header = new Node<E>(null, null, null);
        tail = new Node<E>(null, header, null);
        header.setNext(tail);
    }

    //Adds element to the front of list
    public void addFirst(E e) {
        addBetween(e, header, header.getNext());
    }

    //Adding element code
    public void addBetween(E e, Node<E> predecessor, Node<E> successor) {
        Node<E> newest = new Node<>(e, predecessor, successor);
        predecessor.setNext(newest);
        successor.setPrev(newest);
        size++;
    }

    //Makes LinkedList Printable
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> p = header.getNext();
        while (p != tail) {
            sb.append(p.getElement());

            p = p.getNext();

            if (p.getNext() != null) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    //Concatenating Lists
    public void concatenate(DoublyLinkedList<E> M) {
        Node<E> lastL = tail.getPrev();
        Node<E> firstM = M.header.getNext();
        Node<E> lastM = M.tail.getPrev();

        //Sets the first of the second list after the last of first list
        lastL.setNext(firstM);
        firstM.setPrev(lastL);

        //Sets the tail of the first list after the second list
        lastM.setNext(tail);
        tail.setPrev(lastM);

        //increases the first lists size based on size of second list
        size += M.size;

        //Resets second list
        M.header.setNext(M.tail);
        M.tail.setPrev(M.header);
        M.size = 0;
    }
}
