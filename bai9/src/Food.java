import java.time.LocalDate;

public class Food extends Produce{

    protected LocalDate lateTime;
    public Food(String id, String name, int day, int month, int year){
        super(id, name);
        lateTime = LocalDate.of(year, month, day);
    }
    public String toString(){
        String str = name + " - " + lateTime;
        return str;
    }
}