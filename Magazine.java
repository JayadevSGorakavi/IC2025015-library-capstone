public class Magazine extends LibraryItem implements Borrowable{
    String issue;
    Magazine(String id, String title, String issue){
        super(id, title);
        this.issue=issue;
    }
    public String getIssue() {
        return issue;
    }
    @Override
    String getType() {
        return "MAGAZINE";
    }
    @Override
    Boolean isBorrowable() {
        return true;
    }
    @Override
    public int getFineRate() {
        return 1;
    }
}
