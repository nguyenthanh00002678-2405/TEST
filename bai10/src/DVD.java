public class DVD extends MediaItems{

    protected String director;
    protected double time;

    public DVD(String id, String name, String director, double time){
        super(id, name);
        this.director = director;
        this.time = time;
    }
    @Override
    public String toString() {
        return name + " - " + director + " - " + time + " (minutes)";
    }
}
