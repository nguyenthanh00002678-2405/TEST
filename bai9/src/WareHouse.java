import java.util.ArrayList;
import java.util.List;

abstract class WareHouse<T extends Produce> {

    protected List<T> wareOfType = new ArrayList<>();

    public void intoWare(T p){
        wareOfType.add(p);
    }
    public void outWare(T p){
        wareOfType.remove(p);
    }
    public void check(){
        for (int i = 0; i < wareOfType.size(); i++){
            System.out.println(wareOfType.get(i));
        }
    }
}
