package Exercise1;

import lists.LinkedPositionalList;
import lists.PositionalList;
import lists.Position;

public class exercise1 {
    public static void main(String[] args) {
        PositionalList<String> list = new LinkedPositionalList<>();

        //Fills List
        Position<String> p0 = list.addLast("0");
        Position<String> p1 = list.addLast("1");
        Position<String> p2 = list.addLast("2");
        Position<String> p3 = list.addLast("3");
        Position<String> p4 = list.addLast("4");
        Position<String> p5 = list.addLast("5");
        Position<String> p6 = list.addLast("6");
        Position<String> p7 = list.addLast("7");
        Position<String> p8 = list.addLast("8");

        //Runs indexOf and displays index
        System.out.println("Index of Element in Position 6: " + indexOf(list, p6));
        System.out.println("Index of Element in Position 8: " + indexOf(list, p8));
        System.out.println("Index of Element in Position 0: " + indexOf(list, p0));
    }

    public static <E> int indexOf(PositionalList<E> list, Position<E> p)
    {
        //Sets index to 0 and current to the start of the list
        int index = 0;
        Position<E> current = list.first();

        //while current isn't null and isn't p
        while(current != null &&  current != p)
        {
            //increase index and current position
            current = list.after(current);
            index++;
        }

        //if current null throw exception
        if (current == null)
        {
            throw new IllegalArgumentException("Position not found");
        }

        //returns index when current is equal to p
        return index;
    }

}