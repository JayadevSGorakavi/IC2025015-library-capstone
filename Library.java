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

    public void addBook(String id, String title, String author) {
    }

    public void addMagazine(String id, String title, String issue) {
    }

    public void addReferenceBook(String id, String title, String author) {
    }

    public void addMember(String type, String id, String name) {
    }

    public int borrowItem(String memberId, String itemId) throws LibraryException {
        return 0;
    }

    public int returnItem(String itemId) throws LibraryException {
        return 0;
    }

    public int advanceDays(int days) {
        return 0;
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
        return new ArrayList<>();
    }
}