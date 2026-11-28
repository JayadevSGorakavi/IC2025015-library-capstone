public class Student extends Member{
    Student(String id, String name){
        super(id, name);
    }
    @Override
    int getMaxItems() {
        return 3;
    }
    @Override
    int getLoanPeriod() {
        return 14;
    }
}
