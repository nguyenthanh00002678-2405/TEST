public class Main {
    static void main() {
        Integer[] num = {5, 1, 6, 3, 2};
        String[] str = {"Java", "C++", "Python"};

        ArrayUtils.<String>sort(str);
        ArrayUtils.<Integer>sort(num);
        for (Integer i:num){
            System.out.print(i + " ");
        }
        System.out.println();
        for (String i: str){
            System.out.print(i + " ");
        }
    }
}