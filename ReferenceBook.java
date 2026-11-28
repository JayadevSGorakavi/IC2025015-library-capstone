public class ReferenceBook extends LibraryItem{
    String author;

    ReferenceBook(String id, String title, String author){
        super(id, title);
        this.author=author;
    }
    public String getAuthor() {
        return author;
    }
    @Override
    String getType() {
        return "REFERENCE";
    }
    @Override
    Boolean isBorrowable() {
        return false;
    }
}
