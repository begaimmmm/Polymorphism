public class EBook extends Book {

    EBook(String title, String author) {
        super(title, author);
    }

    @Override
    void getFormat() {
        System.out.println("Digital format");
    }
}
