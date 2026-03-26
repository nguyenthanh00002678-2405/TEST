public class Technician extends Employee{

    protected double overtimeHours;

    public Technician(String id, String name, double baseSalary, double overtimeHours){
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
    }
    @Override
    public double calculatePay() {
        return baseSalary + overtimeHours * 20000;
    }
    public void work() {
        System.out.println("Equipment installation");
    }
    @Override
    public void display() {
        super.display();
        work();
    }
}
