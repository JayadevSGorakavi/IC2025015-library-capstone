abstract class LibraryItem {
    String id;
    String title;
    Loan currentLoan=null;

    public LibraryItem(String id, String title){
        this.id=id;
        this.title=title;
    }

    public String getId(){
        return this.id;
    }
    public String getTitle(){
        return this.title;
    }
    public Boolean isAvailable(){
        return currentLoan==null;
    }
    public Loan getCurrentLoan(){
        return currentLoan;
    }
    public void setCurrentLoan(Loan loan){
        this.currentLoan=loan;
    }
    abstract Boolean isBorrowable();
    abstract String getType();
}
