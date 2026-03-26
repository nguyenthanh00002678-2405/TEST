public class Main {
    public int gcd(int a, int b) {
        if (b <= 0 || a <= 0) {
            return -1;
        }

        if (a < b) {
            int c = a;
            a = b;
            b = c;
        }
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
    public static void main(String[] args) {
        Main sol = new Main();
        int [][] testCases =  {{5, 10}, {8, 100}, {10,88}};
        System.out.println("Ket Qua Kiem Thu");
        for (int i = 0; i < testCases.length; i++){
            int res = sol.gcd(testCases[i][0], testCases[i][1]);
            System.out.println("gcd(" + testCases[i][0] + ", " + testCases[i][1] + ") = " + res);
        }
    }
}