import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\|");
            for (int i = 0; i < parts.length; i++) {
                parts[i] = parts[i].trim();
            }
            try{
                switch(parts[0]){
                    case "ADD_BOOK":
                        lib.addBook(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                        break;
                    case "ADD_MAGAZINE":
                        lib.addMagazine(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                        break;
                    case "ADD_REFERENCE":
                        lib.addReferenceBook(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                        break;
                    case "ADD_MEMBER":
                        lib.addMember(parts[1], parts[2], parts[3]);
                        System.out.println("OK");
                        break;
                    case "INVENTORY":
                        List<LibraryItem> inv=lib.getInventory();
                        if(inv.size()==0) System.out.println("NONE");
                        else{
                            for(LibraryItem item: inv){
                                String status;
                                if(!item.isBorrowable()) status="NOT_BORROWABLE";
                                else if(item.isAvailable()) status="AVAILABLE";
                                else{
                                    status="ON_LOAN|"+item.getCurrentLoan().getMember().getId();
                                }
                                System.out.println(item.getId()+"|"+item.getType()+"|"+status);
                            }
                        }
                        break;
                    case "BORROW":
                        int due=lib.borrowItem(parts[1], parts[2]);
                        System.out.println("BORROWED|DUE|"+due);
                        break;
                    case "RETURN":
                        int fine=lib.returnItem(parts[1]);
                        System.out.println("RETURNED|FINE|"+fine);
                        break;
                    case "ADVANCE":
                        int day=lib.advanceDays(Integer.parseInt(parts[1]));
                        System.out.println("DAY|" +day);
                        break;
                }
            }
            catch(LibraryException e){
                System.out.println("ERROR "+e.getMessage());
            }
            
        }
    }
}
