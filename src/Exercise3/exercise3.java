package Exercise3;

import ExampleCode.HeapPriorityQueue;
import ExampleCode.Entry;
import ExampleCode.DefaultComparator;
import java.util.ArrayList;
import java.util.Comparator;

public class exercise3 {
    public static void main(String[] args) {
        heap.add(5);
        heap.add(10);
        heap.add(15);
        heap.add(20);
        heap.add(25);

        System.out.print("Original Heap: ");
        printHeap();
        System.out.println("\n");

        //New key to be inserted into heap
        insert(2);

        System.out.print("After Uphead: ");
        printHeap();
    }

    //Create Heap array
    private static ArrayList<Integer> heap = new ArrayList<>();

    //Upheap Recursively
    private static void upheap(int j) {

        //if j = 0 then the root has been reached already
        if (j == 0) {
            return;
        }

        //initialize parent
        int parent = (j - 1) / 2;

        //swap child and parent if child is smaller
        if (heap.get(j) < heap.get(parent)) {
            int temp = heap.get(j);
            heap.set(j, heap.get(parent));
            heap.set(parent, temp);

            //recurse until reached root
            upheap(parent);


        }
    }

    //Needed to insert keys into the heap
    public static void insert(int key) {
        heap.add(key);
        upheap(heap.size() - 1);
    }

    //Needed to print
    public static void printHeap(){
        for (int i : heap) {
            System.out.print(i + " ");
        }
    }

}
