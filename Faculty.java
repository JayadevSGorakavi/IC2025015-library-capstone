public class Faculty extends Member{
    Faculty(String id, String name){
        super(id, name);
    }
    @Override
    int getMaxItems() {
        return 5;
    }
    @Override
    int getLoanPeriod() {
        return 30;
    }
}
