public class Printedbook extends Book {

    Printedbook(String title, String author) {
        super(title, author);
    }

    @Override
    void getFormat() {
        System.out.println("Paper format");
    }
}
