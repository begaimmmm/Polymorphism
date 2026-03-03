import java.util.ArrayList;

public class task1 {
    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();
        books.add(new Printedbook("War and Peace", "Leo Tolstoy"));
        books.add(new Printedbook("Crime and Punishment", "Fyodor Dostoevsky"));
        books.add(new EBook("The Master and Margarita", "Mikhail Bulgakov"));

        for (Book b : books) {
            System.out.println("Title: " + b.title + " | Author: " + b.author);
            b.getFormat();
            System.out.println();
        }
    }
}