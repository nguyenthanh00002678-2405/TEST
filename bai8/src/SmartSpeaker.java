public class SmartSpeaker extends SmartDevice implements canAdjustable, canWifiConnect{

    public SmartSpeaker(String id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public void adjustDown() {
        System.out.println("Down the volume");
    }
    @Override
    public void adjustUp() {
        System.out.println("Up the volume");
    }
    @Override
    public void connectWifi() {
        System.out.println(name + "connected to wifi");
    }
}
