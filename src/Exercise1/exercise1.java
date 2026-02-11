package Exercise1;

public class exercise1 {

    public static int example1(int[] arr) {
        int n = arr.length, total = 0;
        for (int j = 0; j < n; j++)
            total += arr[j];
        return total;
    }

    //Example 1
    // Big-Oh = O(n)
    // Example 1 uses Linear Loop, constant iteration

    public static int example2(int[] arr) {
        int n = arr.length, total = 0;
        for (int j = 0; j < n; j += 2)    // note the increment of 2
            total += arr[j];
        return total;
    }
    //Example 2
    // Big-Oh = O(n)
    //Incrementing by 2 doesn't change linearity, constant factors ignored


    public static int example3(int[] arr) {
        int n = arr.length, total = 0;
        for (int j = 0; j < n; j++)       // loop from 0 to n-1
            for (int k = 0; k <= j; k++)    // loop from 0 to j
                total += arr[j];
        return total;
    }

    //Example 3
    // Big-Oh = O(n^2)
    //Nested Looping, n^2/2


    public static int example4(int[] arr) {
        int n = arr.length, prefix = 0, total = 0;
        for (int j = 0; j < n; j++) {     // loop from 0 to n-1
            prefix += arr[j];
            total += prefix;
        }
        return total;
    }

    //Example 4
    // Big-Oh = O(n)
    //Prefix doesn't change linearity, still constant iteration


    public static int example5(int[] first, int[] second) { // assume equal-length arrays
        int n = first.length, count = 0;
        for (int i = 0; i < n; i++) {     // loop from 0 to n-1
            int total = 0;
            for (int j = 0; j < n; j++)     // loop from 0 to n-1
                for (int k = 0; k <= j; k++)  // loop from 0 to j
                    total += first[k];
            if (second[i] == total) count++;
        }
        return count;
    }

    //Example 5
    // Big-Oh = O(n^3)
    //Three nested loops, n * n * n = n^3

}


