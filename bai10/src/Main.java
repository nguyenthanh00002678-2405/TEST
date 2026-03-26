import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Book b1 = new Book("B01", "Lập trình Java", "Nguyễn Văn A", 350);
        Book b2 = new Book("B02", "Cấu trúc dữ liệu", "Trần Thị B", 420);
        Book b3 = new Book("B03", "Clean Code", "Robert C. Martin", 464);
        Book b4 = new Book("B04", "Design Patterns", "Gang of Four", 395);
        Book b5 = new Book("B05", "Head First Java", "Kathy Sierra", 720);

        DVD d1 = new DVD("D01", "Inception", "Christopher Nolan", 148.5);
        DVD d2 = new DVD("D02", "The Matrix", "Lana Wachowski", 136.0);
        DVD d3 = new DVD("D03", "Interstellar", "Christopher Nolan", 169.0);
        DVD d4 = new DVD("D04", "Avatar", "James Cameron", 162.0);
        DVD d5 = new DVD("D05", "Titanic", "James Cameron", 195.0);

        LibrarySection<Book> libraryBook = new LibrarySection<Book>(){};
        LibrarySection<DVD> libraryDVD = new LibrarySection<DVD>() {};

        libraryBook.add(b1);
        libraryBook.add(b2);
        libraryBook.add(b3);
        libraryBook.add(b4);
        libraryBook.add(b5);
        libraryDVD.add(d1);
        libraryDVD.add(d2);
        libraryDVD.add(d3);
        libraryDVD.add(d4);
        libraryDVD.add(d5);

        libraryDVD.display();
        System.out.println();
        libraryBook.display();

    }
}