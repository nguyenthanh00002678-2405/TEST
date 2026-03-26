import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of devices");
        int qua = sc.nextInt();
        sc.nextLine();
        System.out.println();
        List<SmartDevice> devices = new ArrayList<>();

        for (int i = 0; i < qua; i++){
            System.out.println("Enter the information of device");
            String[] inf = sc.nextLine().split(" ");
            if (inf[0].equals("L")){
                devices.add(new SmartLight(inf[1], inf[2]));
            } else if(inf[0].equals("AC")){
                devices.add(new AirConditioner(inf[1], inf[2]));
            } else if (inf[0].equals("S")) {
                devices.add(new SmartSpeaker(inf[1], inf[2]));
            } else {
                devices.add(new AutoBlind(inf[1], inf[2]));
            }
            System.out.println();
        }
        Hub h = new Hub(devices);
        h.turnOffAll();
        System.out.println();
        h.setUpWifi();
        sc.close();
    }
}