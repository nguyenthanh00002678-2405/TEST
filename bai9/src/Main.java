import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Food f1 = new Food("F01", "Sữa tươi Vinamilk", 25, 10, 2026);
        Food f2 = new Food("F02", "Bánh mì gối", 24, 3, 2026);
        Food f3 = new Food("F03", "Thịt bò Kobe", 28, 3, 2026);
        Food f4 = new Food("F04", "Rau cải thìa", 25, 3, 2026);
        Food f5 = new Food("F05", "Nước ép cam", 1, 12, 2026);

        Electronic e1 = new Electronic("E01", "Smart Tivi Samsung", 24);
        Electronic e2 = new Electronic("E02", "Tủ lạnh Panasonic", 36);
        Electronic e3 = new Electronic("E03", "Máy giặt LG", 24);
        Electronic e4 = new Electronic("E04", "Laptop Dell XPS", 12);
        Electronic e5 = new Electronic("E05", "iPhone 15 Pro", 12);

        WareHouse<Electronic> wareElectronic = new WareHouse<Electronic>() {};
        WareHouse<Food> wareFood = new WareHouse<Food>() {};
        wareFood.intoWare(f1);
        wareFood.intoWare(f2);
        wareFood.intoWare(f3);
        wareFood.intoWare(f4);
        wareFood.intoWare(f5);
        wareElectronic.intoWare(e1);
        wareElectronic.intoWare(e2);
        wareElectronic.intoWare(e3);
        wareElectronic.intoWare(e4);
        wareElectronic.intoWare(e5);
        System.out.println();
        wareElectronic.check();
        System.out.println();
        wareFood.check();

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number of produces");
//        int qua = sc.nextInt();
//        sc.nextLine();
//
//        for (int i = 0; i < qua; i++){
//            System.out.println("Enter the information");
//            String[] inf = sc.nextLine().split(" ");

        
    }
}