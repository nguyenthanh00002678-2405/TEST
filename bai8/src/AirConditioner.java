public class AirConditioner extends SmartDevice implements canWifiConnect{

    public AirConditioner(String id, String name){
        this.id = id;
        this.name = name;
    }
    @Override
    public void connectWifi() {
        System.out.println(name + "connected to wifi");
    }
}
