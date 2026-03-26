abstract class SmartDevice {

    protected String id;
    protected String name;
    protected String status = "Off";

    public void turnON(){
        System.out.println(name + " turned on");
    }
    public void turnOff(){
        System.out.println(name + " turned off");
    }
}
interface canWifiConnect{
    public void connectWifi();
}
interface canAdjustable{
    public void adjustUp();
    public void adjustDown();
}
