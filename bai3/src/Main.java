import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of employees");
        int qua = sc.nextInt();
        sc.nextLine();
        Employee[] em = new Employee[qua];

        for (int i = 0; i < qua; i++){
            System.out.println("Enter the information of employee " + (i + 1));
            String[] inf = sc.nextLine().split(" ");

            if (inf[0].equals("O")) {
                OfficeWorker owi = new OfficeWorker(inf[1], inf[2], Double.parseDouble(inf[3]));
                em[i] = owi;
            } else {
                Technician ti = new Technician(inf[1], inf[2], Double.parseDouble(inf[3]), Double.parseDouble(inf[4]));
                em[i] = ti;
            }
        }
        for (Employee i: em){
            i.display();
            System.out.println();
        }

    }
}