package Exercise2;

import java.util.Stack;

public class exercise2 {
    public static void main(String[] args)
    {
        //Create Stack S and T
        Stack<String> S = new Stack<>();
        Stack<String> T = new Stack<>();

        //S = ABC
        S.push("c");
        S.push("b");
        S.push("a");

        //T = XYZ
        T.push("z");
        T.push("y");
        T.push("x");

        System.out.println("Original S Stack: " + S);
        System.out.println("Original T Stack: " + T);

        //T = CBAXYZ Bottom of S at Top of T
        transfer(S, T);
        System.out.println();

        System.out.println("After transfer S: " + S);
        System.out.println("After transfer T: " + T);


    }

    public static <E> void transfer(Stack<E> S, Stack<E> T)
    {
        //While S isn't empty pop top of S and push into top of T
        while (!S.empty())
        {
            T.push(S.pop());
        }
    }
}
