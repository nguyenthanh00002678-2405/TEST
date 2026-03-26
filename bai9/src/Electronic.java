import java.time.LocalDate;

public class Electronic extends Produce{

    protected int timeGuarantee;

    public Electronic(String id, String name, int guaranteeMonth){
        super(id, name);
        timeGuarantee = guaranteeMonth;
    }
    public String toString(){
        String str = name + " - " + timeGuarantee;
        return str;
    }
}
