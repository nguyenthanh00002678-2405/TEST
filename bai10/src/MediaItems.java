import java.util.ArrayList;
import java.util.List;

public class MediaItems{

    protected String id;
    protected String name;

    public MediaItems(String id, String name){
        this.id = id;
        this.name = name;
    }
}
abstract class LibrarySection<T extends MediaItems> {

    protected List<T> LibraryType = new ArrayList<>();

    public void add(T m){
        LibraryType.add(m);
    }
    public void remove(T m){
        LibraryType.remove(m);
    }
    public void display(){
        for (int i = 0; i < LibraryType.size(); i++){
            System.out.println(LibraryType.get(i));
        }
    }
}
