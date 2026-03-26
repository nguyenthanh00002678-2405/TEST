public class Main {

    public long revesre(int n) {
        long res = 0;
        int c = 0;
        if (n < 0) {
            c = -n;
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

        if (n < 0) {
            return 0 - res;
        } else {
            return res;
        }
    }
    public static void main(String[] args) {
        int [] testCases = {0, 10, -100, 19, 8, 1532, 1231, 1135499999};
        Main sol = new Main();
        System.out.println("Ket Qua Kiem Thu");
        for (int n: testCases) {
            long resverse = sol.revesre(n);
            System.out.println("So dao nguoc cua " + n + " la " + resverse);
            }
        }
    }
