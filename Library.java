import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Map;
import java.util.List;


public class Library {
    private Map<String, LibraryItem> items = new TreeMap<>();
    private Map<String, Member> members = new HashMap<>();
    private Map<String, Loan> activeLoans = new HashMap<>();
    private int currentDay = 0;

    public void addBook(String id, String title, String author){
        items.put(id, new Book(id, title, author));
    } 

    public void addMagazine(String id, String title, String issue) {
        items.put(id, new Magazine(id, title, issue));
    }

    public void addReferenceBook(String id, String title, String author) {
        items.put(id, new ReferenceBook(id, title, author));
    }

    public void addMember(String type, String id, String name) {
        String s=type.toUpperCase();
        if(s.equals("STUDENT")) members.put(id,new Student(id, name));
        else if(s.equals("STAFF")) members.put(id,new Staff(id, name));
        else if(s.equals("FACULTY")) members.put(id,new Faculty(id, name));
    }

    public int borrowItem(String memberId, String itemId) throws LibraryException {
        Member m=members.get(memberId);
        if(m==null) throw new MemberNotFoundException(memberId);
        LibraryItem item=items.get(itemId);
        if(item==null) throw new ItemNotFoundException(itemId);

        if(!item.isBorrowable()) throw new ItemNotAvailableException(itemId+" is not borrowable");
        if(!item.isAvailable()) throw new ItemNotAvailableException(itemId+" is not available");
        if(!m.canBorrow()) throw new BorrowLimitExceededException(memberId, m.getMaxItems());
        int dueDay= currentDay+m.getLoanPeriod();
        Loan loan=new Loan(item, m, dueDay);
        item.setCurrentLoan(loan);
        m.addLoan(loan);
        activeLoans.put(itemId, loan);
        return dueDay;
    }

    public int returnItem(String itemId) throws LibraryException {
        LibraryItem item= items.get(itemId);
        if(item==null) throw new ItemNotFoundException(itemId);
        Loan loan=activeLoans.get(itemId);
        if(loan==null) throw new ItemNotOnLoanException(itemId);
        int fine=loan.calculateFine(currentDay);
        item.setCurrentLoan(null);
        loan.getMember().removeLoan(loan);
        activeLoans.remove(itemId);
        return fine;
    }

    public int advanceDays(int days) {
        this.currentDay+=days;
        return this.currentDay;
    }

    public List<LibraryItem> searchItems(String query) {
        return new ArrayList<>();
    }

    public List<Loan> getMemberLoans(String memberId) throws LibraryException {
        return new ArrayList<>();
    }

    public List<Loan> getOverdueLoans() {
        return new ArrayList<>();
    }

    public List<LibraryItem> getInventory() {
        return new ArrayList<>(items.values());
    }
}