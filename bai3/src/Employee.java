interface IWorkable {
    public void work();
}
abstract class Employee implements IWorkable {

    protected String id;
    protected String name;
    protected double baseSalary;

    public abstract double calculatePay();

    public void display(){
        System.out.println(name + " - Pay: " + calculatePay());
    }
}

