package Exercise1;

import ExampleCode.TreeMap1;

public class exercise1 {
    public static void main(String[] args)
    {
        //Create Tree Map to Test
        TreeMap1<Integer, String> map = new TreeMap1<>();

        //Insert Elements into Tree
        map.put(50, "A");
        map.put(30, "B");
        map.put(80, "C");
        map.put(20, "D");
        map.put(40, "E");
        map.put(90, "F");
        map.put(10, "G");
        map.put(60, "H");
        map.put(70, "I");

        //Test Size
        System.out.println("Size of Tree: " + map.size());

        //Test Searching
        System.out.println("Finding Key 30: " + map.get(30));
        System.out.println("Finding Key 50: " + map.get(50));
        System.out.println("Finding Key 70: " + map.get(70));
        System.out.println("Finding Key 10: " + map.get(10));
        System.out.println("Finding Key 100 (Null): " + map.get(100));
    }
}

