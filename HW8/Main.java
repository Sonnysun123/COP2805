package cop2805;
public class Main {
    public final static int n = 100;
    public static void main(String[] args) {
        recursiveFib rec = new recursiveFib();
        dynamicFib dyn = new dynamicFib();
        rec.start();
        dyn.start();
    }
}

class recursiveFib extends Thread {
    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        int result = fib(Main.n);
        long endtime = System.currentTimeMillis() - startTime;

        System.out.println("Recursive Fibonacci result: " + result + " in " + endtime + "ms");
    }

    private int fib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }
}

class dynamicFib extends Thread {
    @Override
    public void run() {
        long startTime = System.currentTimeMillis();
        int result = fib(Main.n);
        long endtime = System.currentTimeMillis() - startTime;

        System.out.println("Dynamic Fibonacci result: " + result + " in " + endtime + "ms");
    }
    private int fib(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int v1 = 0;
        int v2 = 1;
        int v3 = 0;
        for (int i = 2; i <= n; i++) {
            v3 = v1 + v2;
            v1 = v2;
            v2 = v3;
        }
        return v3;
    }
}
