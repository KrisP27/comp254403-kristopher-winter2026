package Exercise1;

public class exercise1 {
    public static void main(String[] args) {
        int m = 20;
        int n = 5;

        System.out.println("The product of " + m + " and " + n + " is: " + linearSum(m, n));
    }

    public static int linearSum(int m, int n) {
    if (n == 0) {
        return 0;
    }

    else {
        //m + m for n amount
        return m + linearSum(m, n-1);
    }
}
}
