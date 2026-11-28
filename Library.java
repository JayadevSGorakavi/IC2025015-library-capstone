import java.util.ArrayList;
import java.util.Comparator;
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

    public int reserveItem(String memberId, String itemId) throws LibraryException {
        Member m = members.get(memberId);
        if (m==null) throw new MemberNotFoundException(memberId);
        LibraryItem item = items.get(itemId);
        if (item==null)throw new ItemNotFoundException(itemId);
        if (!item.isBorrowable()) throw new ReservationNotAllowedException(itemId+" is not borrowable");
        if (item.isAvailable()) throw new ReservationNotAllowedException(itemId+" is currently available");
        if (item.getCurrentLoan().getMember().getId().equals(memberId)) throw new ReservationNotAllowedException(memberId+" already holds "+itemId);
        if (item.getReservationQueue().contains(m)) throw new ReservationNotAllowedException(memberId+" already reserved "+itemId);
        item.getReservationQueue().add(m);
        return item.getReservationQueue().size();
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
        while (!item.getReservationQueue().isEmpty()) {
            Member next = item.getReservationQueue().poll();
            if (next.canBorrow()){
                int dueDay = currentDay + next.getLoanPeriod();
                Loan nextLoan = new Loan(item, next, dueDay);
                item.setCurrentLoan(nextLoan);
                next.addLoan(nextLoan);
                activeLoans.put(itemId, nextLoan);
                break;
            }
        }
        return fine;
    }

    public int advanceDays(int days) {
        this.currentDay+=days;
        return this.currentDay;
    }

    public List<LibraryItem> searchItems(String query) {
        List<LibraryItem> result = new ArrayList<>();
        String q=query.toLowerCase();
        for(LibraryItem item: items.values()){
            if(item.getTitle().toLowerCase().contains(q)){
                result.add(item);
            }
            else if (item instanceof Book && ((Book) item).getAuthor().toLowerCase().contains(q)) {
                result.add(item);
            }
            else if (item instanceof ReferenceBook && ((ReferenceBook) item).getAuthor().toLowerCase().contains(q)) {
                result.add(item);
            }
            else if (item instanceof Magazine && ((Magazine) item).getIssue().toLowerCase().contains(q)) {
                result.add(item);
            }
        }
        return result;
    }

    public List<Loan> getMemberLoans(String memberId) throws LibraryException {
        Member m=members.get(memberId);
        if(m==null) throw new MemberNotFoundException(memberId);
        List<Loan> list=new ArrayList<>(m.getLoans());
        list.sort(Comparator.comparingInt(Loan::getDueDay).thenComparing(l->l.getItem().getId()));
        return list;
    }

    public List<Loan> getOverdueLoans() {
        List<Loan> list= new ArrayList<>();
        for (Loan loan:activeLoans.values()){
            if(loan.isOverdue(currentDay)) list.add(loan);
        }
        list.sort(Comparator.comparingInt((Loan l)->l.getDaysLate(currentDay)).reversed().thenComparing(l->l.getItem().getId()));
        return list;
    }

    


    public List<LibraryItem> getInventory() {
        return new ArrayList<>(items.values());
    }
    public int getCurrentDay() {
        return currentDay;
    }
}
