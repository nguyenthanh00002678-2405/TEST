public class Book extends MediaItems{

    protected String author;
    protected int numberPage;

    public Book(String id, String name, String author, int numberPage){
        super(id, name);
        this.author = author;
        this.numberPage = numberPage;
    }
    @Override
    public String toString() {
        return name + " - " + author + " - " + numberPage;
    }
}
