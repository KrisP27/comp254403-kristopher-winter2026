package Exercise3;

import java.util.Arrays;
import java.util.Random;

public class exercise3 {
    public static void main(String[] args) {
        //Binary Search
        //Unique 1
        Random rand = new Random();
        int low = 1, high = 100000, max = 0;
        double elapsed = 0;

        //loops until checked every value
        while (low <= high) {
            int mid = (low + high) / 2; //middle point of values
            int[] experiment = new int[mid];

            //Fill array so experiment works
            for (int i = 0; i < mid; i++) {
                experiment[i] = rand.nextInt(mid * 10);
            }

            //Run experiment
            long startTime = System.nanoTime();
            unique1(experiment);
            long endTime = System.nanoTime();
            elapsed = (endTime - startTime) / 1_000_000_000.0;

            //Record time
            elapsed = (endTime - startTime) / 1000.0;

            if (elapsed <= 60) {
                max = mid; //record value if under 60 seconds

                low = mid + 1; //increase value to try higher number
            }

            else {
                high = mid - 1; //decease value to try lower number
            }
        }

        System.out.println("Unique 1");
        System.out.println("Largest N : " + max + ", For Elapsed Time: " + elapsed + " seconds");
        System.out.println();



        // // // // // // // // // // // // // // // // // // // // // // // // //
        // // // // // // // // // // // // // // // // // // // // // // // // //
        // // // // // // // // // // // // // // // // // // // // // // // // //


        //Unique 2
        int low2 = 1, high2 = 1000000, max2 = 0;
        double elapsed2 = 0;

        //loops until checked every value
        while (low2 <= high2) {
            int mid2 = (low2 + high2) / 2; //middle point of values
            int[] experiment2 = new int[mid2];

            //Fill Array so experiment works
            for (int i = 0; i < mid2; i++) {
                experiment2[i] = rand.nextInt(mid2 * 10);
            }


            //Run experiment
            long startTime2 = System.nanoTime();
            unique2(experiment2);
            long endTime2 = System.nanoTime();
            elapsed2 = (endTime2 - startTime2) / 1_000_000_000.0;

            if (elapsed2 <= 60) {
                max2 = mid2; //record value if under 60 seconds

                low2 = mid2 + 1; //increase value to try higher number
            }

            else {
                high2 = mid2 - 1; //decease value to try lower number
            }
        }

        System.out.println("Unique 2");
        System.out.println("Largest N : " + max2 + ", For Elapsed Time: " + elapsed2 + " seconds");
    }



    //Unique 1
    public static boolean unique1(int[] data) {
    int n = data.length;
    for (int j=0; j < n-1; j++)
      for (int k=j+1; k < n; k++)
        if (data[j] == data[k])
          return false;                    // found duplicate pair
    return true;                           // if we reach this, elements are unique
  }


  //Unique2
    public static boolean unique2(int[] data) {
    int n = data.length;
    int[] temp = Arrays.copyOf(data, n);   // make copy of data
    Arrays.sort(temp);                     // and sort the copy
    for (int j=0; j < n-1; j++)
      if (temp[j] == temp[j+1])            // check neighboring entries
        return false;                      // found duplicate pair
    return true;                           // if we reach this, elements are unique
  }
}
