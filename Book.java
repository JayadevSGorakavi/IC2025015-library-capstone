public class Book extends LibraryItem implements Borrowable{
    String author;
    Book(String id, String title, String author){
        super(id, title);
        this.author=author;

    }

    public String getAuthor() {
        return author;
    }

    @Override 
    public String getType(){
        return "BOOK";
    }
    @Override 
    public Boolean isBorrowable(){
        return true;
    }
    @Override
    public int getFineRate() {
        return 2;
    }
}
