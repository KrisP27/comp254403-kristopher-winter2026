package Exercise3;

public class exercise3 {
    public static void main(String[] args) {

        //Original Queue
        LinkedQueue<Integer> Q1 = new LinkedQueue<>();

        //Q2
        LinkedQueue<Integer> Q2 = new LinkedQueue<>();

        //Original = 1 2 3
        Q1.enqueue(1);
        Q1.enqueue(2);
        Q1.enqueue(3);

        //Q2 = 4 5 6
        Q2.enqueue(4);
        Q2.enqueue(5);
        Q2.enqueue(6);

        System.out.println("Before Concatenation: ");
        System.out.print("Q1: "); Q1.print(); //123
        System.out.print("Q2: "); Q2.print(); //456

        Q1.concatenate(Q2);

        System.out.println("After Concatenation: ");
        System.out.print("Q1: "); Q1.print(); //123456
        System.out.print("Q2: "); Q2.print(); //Null
    }

    //LinkedQueue Class
    public static class LinkedQueue<E> {
        private Node<E> head = null;
        private Node<E> tail = null;
        private int size = 0;

        //Class
        private static class Node<E> {
            E e;
            Node<E> next;
            public Node(E e, Node<E> next) {
                this.e = e;
                this.next = next;
            }
        }

        //Enqueue (Adds to the end of the queue)
        public void enqueue(E e) {
            Node<E> newNode = new Node<>(e, null);

            //if empty queue make head
            if (isEmpty()) {
                head = newNode;
            }

            //Else place after the tail
            else
            {
                tail.next = newNode;
            }

            //Make it the tail and increase the size of the queue
            tail = newNode;
            size++;
        }

        //Dequeue (Removes from the front of queue)
        public E dequeue() {

            //Cannot remove from an empty queue
            if (isEmpty())
            {
                throw new IllegalStateException("Queue is empty");
            }

            //Changes head to second element in queue and decreases size
            E e = head.e;
            head = head.next;
            size--;

            //If the queue is now empty make tail empty
            if (isEmpty())
            {
                tail = null;
            }

            //Returns the removed Element
            return e;
        }

        //printing queue
        public void print()
        {
            Node<E> current = head;
            while (current != null)
            {
                System.out.print(current.e + " ");
                current = current.next;
            }
            System.out.println();
        }

            public void concatenate(LinkedQueue<E> Q2)
            {
                //Cannot remove from empty Queue
                if  (Q2.isEmpty())
                {
                    return;
                }

                //If Original is Empty Point Head and Tail to Q2
                if (this.isEmpty())
                {
                    this.head = Q2.head;
                    this.tail = Q2.tail;
                }

                //Else link tail to Q2 head
                else
                {
                    this.tail.next = Q2.head;
                    this.tail = Q2.tail;
                }

                //Increase size with the size of Q2
                this.size += Q2.size;

                //Empty Q2 queue
                Q2.head = null;
                Q2.tail = null;
                Q2.size = 0;
            }

            public boolean isEmpty()
            {
                return size == 0;
            }

            public int size()
            {
                return size;
            }
    }
}
