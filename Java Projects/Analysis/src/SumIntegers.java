public class SumIntegers {

    public static long sumA(int n) {
        long sum = 0;
        for (long i = 0; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    public static long sumB(int n) {
        long sum = 0;
        for (long i = 0; i <= n; i++) {
            for (long j = 1; j <= i; j++) {
                sum = sum + 1;
            }
        }
        return sum;
    }

    public static long sumC(int n) {
        long sum = 0;
        sum = n * (n + 1) / 2;
        return sum;
    }

    public static void main(String[] args) {
        long start, duration;
        int n = 10000;

        start = System.nanoTime();
        System.out.println("sumA to "+ n +" = " + sumA(n));
        duration = System.nanoTime() - start;
        System.out.println(duration + " ns");

        start = System.nanoTime();
        System.out.println("sumB to "+ n +" = " + sumB(n));
        duration = System.nanoTime() - start;
        System.out.println(duration + " ns");

        start = System.nanoTime();
        System.out.println("sumC to "+ n +" = " + sumC(n));
        duration = System.nanoTime() - start;
        System.out.println(duration + " ns");
    }
}
