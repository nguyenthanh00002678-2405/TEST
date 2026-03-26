public class OfficeWorker extends Employee{

    public OfficeWorker(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public void work() {
        System.out.println("Drafting documents");
    }
    @Override
    public double calculatePay() {
        return baseSalary;
    }
    @Override
    public void display() {
        super.display();
        work();
    }
}
