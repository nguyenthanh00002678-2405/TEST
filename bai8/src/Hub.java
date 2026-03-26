import java.util.List;

public class Hub {

    protected List<SmartDevice> listOfDevice;

    public Hub(List<SmartDevice> listOfDevice){
        this.listOfDevice = listOfDevice;
    }

    public void turnOffAll(){
        System.out.println("Turn off all device:");
        for (SmartDevice s: listOfDevice){
            s.turnOff();
        }
    }
    public void setUpWifi(){
        System.out.println("Set up wifi:");
        for (SmartDevice s: listOfDevice){
            if (s instanceof canWifiConnect){
                ((canWifiConnect) s).connectWifi();
            }
        }
    }
}
