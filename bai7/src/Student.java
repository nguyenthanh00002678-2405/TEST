import java.util.List;

public class Student {
    private String id;
    private String name;
    private double gpa;

    public Student() {
        id = "";
        name = "";
        gpa = 0;
    }

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        gpa = 0;
    }

    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public void setId(String new_id) {
        if (id == "") {
            System.out.println("Đã thay đổi id rỗng");
            id = new_id;
        } else {
            System.out.println("Đã có id không thể thay đổi");
        }
    }

    public void setName(String new_name) {
        System.out.println("Cập nhập thành công");
        name = new_name;
    }

    public void setGpa(double new_gpa) {
        if (new_gpa >= 0 && new_gpa <= 4) {
            System.out.println("Cập nhập thành công");
            gpa = new_gpa;
        } else {
            System.out.println("Gpa không hợp lệ");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public String toString() {
        String pr = getId() + getName() + getGpa();
        return pr;
    }
}

