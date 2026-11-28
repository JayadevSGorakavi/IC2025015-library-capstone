public class Staff extends Member{
    Staff(String id, String name){
        super(id, name);
    }
    @Override
    int getMaxItems() {
        return 4;
    }
    @Override
    int getLoanPeriod() {
        return 21;
    }
}
