import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<LibraryItem> items = Arrays.asList(
            new Book("B1", "Clean Code", "Robert Martin"),
            new Magazine("M1", "ACM Queue", "Vol 24"),
            new ReferenceBook("R1", "CLRS", "Cormen")
        );

        for (LibraryItem item : items) {
            int fine;
            if(item instanceof Borrowable){
                fine=((Borrowable) item).getFineRate();
            }
            else{
                fine=0;
            }
            System.out.println(item.getId() + " | " + item.getType() + " | borrowable=" + item.isBorrowable() + " | fine=" + fine);
        }

        List<Member> members = Arrays.asList(
            new Student("S1", "Aarav"),
            new Staff("ST1", "Aryan"),
            new Faculty("F1", "Hitesh")
        );

        for (Member m : members) {
            System.out.println(m.getId() + " | max=" + m.getMaxItems() + " | days=" + m.getLoanPeriod());
        }
    }
}
