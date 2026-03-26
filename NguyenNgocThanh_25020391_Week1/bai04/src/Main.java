public class Main {

    public long fibonacci(long n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1 || n == 2) {
            return 1;
        }
        long f0 = 0;
        long f1 = 1;
        long fn = 0;
        for (int i = 2; i <= n; i++) {
            fn = f0 + f1;
            if (fn < 0 || fn < f1) {
                return Long.MAX_VALUE;
            }
            f0 = f1;
            f1 = fn;
        }
        return fn;
    }
    public static void main(String[] args) {
        Main sol = new Main();
        long [] testCases = {-5, 8, 0, -9, 10 ,50, 90, 100};
        System.out.println("Ket Qua Kiem Thu");

        for (int i = 0; i < testCases.length; i++) {
            long res = sol.fibonacci(testCases[i]);
            if (res == Long.MAX_VALUE) {
                System.out.println("Tran so");
            } else {
                System.out.println("f(" + testCases[i] + ") = " + res);
            }
        }
    }
}

