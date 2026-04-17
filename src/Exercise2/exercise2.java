package Exercise2;

import ExampleCode.LinkedQueue;

public class exercise2 {
//Bottom Up Merge Sort Using Queue Inside Queue

    public static void main(String[] args) {
        //Create Item List
        LinkedQueue<Integer> item = new LinkedQueue<>();
        item.enqueue(7);
        item.enqueue(1);
        item.enqueue(5);
        item.enqueue(6);
        item.enqueue(3);
        item.enqueue(9);
        item.enqueue(8);
        item.enqueue(2);
        item.enqueue(4);

        //Before
        System.out.print("Collection of Items: ");
        printQueue(item);

        //Sort
        LinkedQueue<Integer> sorted = mergeSort(item);

        //After
        System.out.print("Sorted Queue of Items: ");
        printQueue(sorted);
    }

    //Main Bottom-Up Merge Sorting Code
    public static <T extends Comparable<T>> LinkedQueue<T> mergeSort(LinkedQueue<T> items)
    {
        //Queue Holding Queues
        LinkedQueue<LinkedQueue<T>> queueofQueues = new LinkedQueue<>();

        //Take each item and turn it into its own queue
        while (!items.isEmpty())
        {
            //Create Queue with single item
            LinkedQueue<T> temp = new LinkedQueue<>();
            temp.enqueue(items.dequeue());

            //Add Queue inside Queue
            queueofQueues.enqueue(temp);
        }

        //Merge the queues until 1 queue remains
        while (queueofQueues.size() > 1)
        {
            //Remove 2 Queues from Queue
            LinkedQueue<T> q1 =  queueofQueues.dequeue();
            LinkedQueue<T> q2 =  queueofQueues.dequeue();

            //Merge Queues Into 1 and Add Queue back to Queue
            queueofQueues.enqueue(merge(q1, q2));
        }

        //Return Final Queue
        return queueofQueues.dequeue();
    }

    //Merge 2 Queues Into 1 Queue
    public static <T extends Comparable<T>> LinkedQueue<T> merge(LinkedQueue<T> q1, LinkedQueue<T> q2)
    {
        LinkedQueue<T> result = new LinkedQueue<>();

        //If Both Queues have elements
        while (!q1.isEmpty() && !q2.isEmpty())
        {
            //If first element in Q1 is smaller than first element of q2
            //Remove element from q1 and add it to result queue
            if (q1.first().compareTo(q2.first()) <= 0)
            {
                result.enqueue(q1.dequeue());
            }

            //If the opposite is true, add first element of q2 to result queue
            else
            {
                result.enqueue(q2.dequeue());
            }
        }

        //If only q1 has elements, add them to result queue
        while (!q1.isEmpty())
        {
            result.enqueue(q1.dequeue());
        }

        //If only q2 has elements, add them to result queue
        while (!q2.isEmpty())
        {
            result.enqueue(q2.dequeue());
        }

        return result;
    }

    //Printing
    public static <T> void printQueue(LinkedQueue<T> q) {

        LinkedQueue<T> temp = new LinkedQueue<>();

        while (!q.isEmpty()) {
            T x = q.dequeue();
            System.out.print(x + " ");
            temp.enqueue(x);
        }

        while (!temp.isEmpty()) {
            q.enqueue(temp.dequeue());
        }

        System.out.println();
    }
}

