public class Main {
    public boolean isParlindrome(int n) {
        Main sol = new Main();
        if (n < 0) {
            return false;
        }
        long res = sol.revesre(n);
        if (n != res) {
            return false;
        }
        return true;
    }
    public long revesre(int n) {
        long res = 0;
        int c = 0;
        if (n < 0) {
            return 0;
        } else {
            c = n;
        }
        while (c > 0) {
            res = res * 10 + c % 10;
            c = (c - c % 10) / 10;
        }
        if (res > Integer.MAX_VALUE || res < Integer.MIN_VALUE) {
            return 0;
        }

        return res;

        }

    public static void main(String[] args) {
        int [] testCases = {0, 10, 100, -19, 8, 1551, -1221, 113549};
        Main sol = new Main();
        System.out.println("Ket Qua Kiem Thu");
        for (int n: testCases) {
            if (sol.isParlindrome(n)) {
                System.out.println(n + " is parlindrome");
            } else {
                System.out.println(n + " is not parlindrome");

            }


        }

    }
}
