public class SmartLight extends SmartDevice implements canAdjustable {

    public SmartLight(String id, String name){
        this.id = id;
        this.name = name;
    }
    @Override
    public void adjustDown() {
        System.out.println("Down the brightness");
    }
    @Override
    public void adjustUp() {
        System.out.println("Up the brightness");
    }
}
