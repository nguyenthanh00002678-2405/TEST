public class Circle extends Shape{

    protected int r;

    public Circle(int x, int y, int r) {
        super(x, y);
        this.r = r;
    }

    @Override
    public void erase() {
        System.out.println("Erase circle at (" + x + ", " + y + ")");
    }
    @Override
    public void draw() {
        System.out.println("Draw circle at (" + x + ", " + y + ")");
    }
    @Override
    public void moveTo(int newX, int newY) {
        super.moveTo(newX, newY);
    }
}
