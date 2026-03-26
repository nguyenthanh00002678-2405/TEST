public class Main {
    static void main() {
        Hero h = new Hero();
        h.fly();
        h.swim();
        h.fight();

        CanSwim s = (CanSwim) h;
        s.swim();

        CanFly f = (CanFly) h;
        f.fly();
    }
}