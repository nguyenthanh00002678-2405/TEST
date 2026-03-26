import java.util.List;

public class Main {
    public void Sort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) {
                    int k = a[i];
                    a[i] = a[j];
                    a[j] = k;
                }
            }
        }
    }

    public void secondLargest(int[] arr) {
       Main sol = new Main();
        sol.Sort(arr);
        System.out.println("Second largest is " + arr[1]);
    }
    public static void main(String[] args) {
        Main sol = new Main();
        int[] testCase = {10, 100, 19, 8, -1551, 1231, 113549};
        sol.secondLargest(testCase);

    }

}
