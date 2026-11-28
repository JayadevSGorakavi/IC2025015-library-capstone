public class Loan {
    LibraryItem item;
    Member member;
    int dueDay;
    Loan(LibraryItem item, Member member, int dueDay){
        this.item=item;
        this.member=member;
        this.dueDay=dueDay;
    }
    public LibraryItem getItem() {
        return item;
    }
    public Member getMember() {
        return member;
    }
    public int getDueDay() {
        return dueDay;
    }

    public Boolean isOverdue(int currentDay){
        return currentDay>dueDay;
    }

    public int getDaysLate(int currentDay){
        return Math.max(0, currentDay-dueDay);
    }

    public int calculateFine(int currentDay){
        return (getDaysLate(currentDay))*((Borrowable)item).getFineRate();
    }
    
}
