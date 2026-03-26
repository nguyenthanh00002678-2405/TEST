public class Main {
    public int sumOfDigits(int n) {
        int res = 0;
        int c = 0;
        if (n < 0) {
            c = -n;
        } else {
            c = n;
        }
        while (c > 0) {
            res = res + c % 10;
            c = (c - c % 10) / 10;
        }
        if (n < 0) {
            return -res;
        } else {
            return res;
        }
    }

    public static void main(String[] args) {
        Main sol = new Main();
        int [] testCases = {10, 100, 19, 8, -1551, 1231, 113549};
        System.out.println("Ket Qua Kiem Thu");
        for (int n: testCases) {
            int r = sol.sumOfDigits(n);
            System.out.println("Sum of digits is " + r);
        }
    }
}
