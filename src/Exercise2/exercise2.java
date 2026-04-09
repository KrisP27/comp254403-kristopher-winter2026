package Exercise2;

import ExampleCode.SortedTableMap;

import java.util.TreeMap;

public class exercise2 {
    public static void main(String[] args)
    {
        //create new map
        SortedTableMap<Integer, String> map = new SortedTableMap<>();

        //insert values into map
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");
        map.put(50, "E");
        map.put(60, "F");

        System.out.println("Map Contains 10, 20, 30, 40, 50, 60");
        System.out.println("Testing Map...");
        System.out.println();
        //Key Test
        System.out.println("Map Contains 10: " + map.containKey(10));
        System.out.println("Map Contains 20: " + map.containKey(20));
        System.out.println("Map Contains 70: " + map.containKey(70));
        System.out.println("Map Contains 50: " + map.containKey(50));
        System.out.println("Map Contains 35: " + map.containKey(35));
        System.out.println("Map Contains 90: " + map.containKey(90));
    }
}
