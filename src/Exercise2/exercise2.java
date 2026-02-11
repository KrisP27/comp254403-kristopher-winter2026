package Exercise2;

public class exercise2 {

    public static void main(String[] args) {
        double[] experiment = new double[60000];

        long startTime = System.currentTimeMillis();
        prefixAverage1(experiment);
        long endTime = System.currentTimeMillis();
        long elapsed = endTime - startTime;

        System.out.println("Elapsed time: " + elapsed + " ms");

        long startTime2 = System.currentTimeMillis();
        prefixAverage2(experiment);
        long endTime2 = System.currentTimeMillis();
        long elapsed2 = endTime2 - startTime2;

        System.out.println("Elapsed time: " + elapsed2 + " ms");

    }

    //PrefixAverage1 O(n^2) slower
    static double[] prefixAverage1(double[] x) {
        int n = x.length;
        double[] a = new double[n];
        for (int j = 0; j < n; j++) {
            double total = 0;
            for (int i = 0; i <= j; i++) {
                total += x[i];
            }
            a[j] = total / (j+1);
        }
        return a;
    }

    //PrefixAverage2 O(n) faster
    static double[] prefixAverage2(double[] x) {
        int n = x.length;
        double[] a = new double[n];
        double total = 0;
        for (int j = 0; j < n; j++) {
            total += x[j];
            a[j] = total/ (j+1);
        }
        return a;
    }

}
