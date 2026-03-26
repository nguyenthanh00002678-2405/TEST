public class Main {
    static void main() {
        DataManager d = new DataManager();
        try {
            d.show();
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }
}