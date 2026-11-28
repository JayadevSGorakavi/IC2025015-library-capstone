import java.util.ArrayList;
import java.util.List;
abstract class Member {
    String id;
    String name;
    List<Loan> loans=new ArrayList<>();
    Member(String id, String name){
        this.id=id;
        this.name=name;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public List<Loan> getLoans() {
        return loans;
    }
    public Boolean canBorrow(){
        return loans.size()<getMaxItems();
    }
    public void addLoan(Loan loan){
        loans.add(loan);
    }
    public void removeLoan(Loan loan){
        loans.remove(loan);
    }
    abstract int getMaxItems();
    abstract int getLoanPeriod();
}
