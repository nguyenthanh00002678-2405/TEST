import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Operation<T>{
    T execute(T a, T b);
}
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of student");
        int qua = sc.nextInt();
        sc.nextLine();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < qua; i++){
            System.out.println("Enter the information of student");
            String[] inf = sc.nextLine().split(" ");
            students.add(new Student(inf[0], inf[1], Double.parseDouble(inf[2])));
        }
        students.removeIf(student -> student.getGpa() < 5.0);
        System.out.println("After removing GPA < 5.0");

        for (Student s: students){
            System.out.println(s);
        }
        students.sort((s1,s2) -> s1.getName().compareTo(s2.getName()));
        System.out.println("After sorting by name");

        for (Student s:students){
            System.out.println(s);
        }
        Operation<Double> add = (a, b) -> (a + b);
        Operation<Double> sub = (a, b) -> (a - b);
        Operation<Double> mul = (a, b) -> (a * b);
        Operation<Double> div = (a, b) -> (a / b);

        System.out.println("Testing Custom Functional Interface (Operation):");
        double x = 10.5;
        double y = 2.0;
        System.out.println(x + " + " + y + " = " + add.execute(x, y));
        System.out.println(x + " - " + y + " = " + sub.execute(x, y));
        System.out.println(x + " * " + y + " = " + mul.execute(x, y));
        System.out.println(x + " / " + y + " = " + div.execute(x, y));
        sc.close();
    }
}
