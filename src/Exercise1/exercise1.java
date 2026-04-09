package Exercise1;

import ExampleCode.ChainHashMap;
import java.util.Random;

public class exercise1 {

    public static void main(String[] args) {
        //ChainHashMap creation using different max load
        ChainHashMap<Integer, Integer> map = new ChainHashMap<>(17, 1.25);
        Random rand = new Random();

        //Insert random keys
        for (int i = 0; i < 1000; i++)
        {
            int key = rand.nextInt(1000);
            int value = i;
            map.put(key, value);
        }

        //Print HashMap Size
        System.out.println("Size of HashMap: " + map.size());
        System.out.println();

        //Test to retrieve keys
        for (int i = 0; i < 10; i++)
        {
            int key = rand.nextInt(1000);
            Integer value = map.get(key);
            System.out.println("Key: " + key + " Value: " + value);
        }
    }
}

