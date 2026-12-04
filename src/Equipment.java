import java.util.ArrayList;

public class Equipment {
    //declare variables
    String borrowers;
    String checkOutDate;
    String administrators;
    String customers;
    boolean available;
    String returnDate;
    String expectedReturnDate;
    boolean checkedOut;


    private ArrayList<Equipment> equipment = new ArrayList<Equipment>();


    //method to check out equipment
    public void checkOutEquipment(Equipment thing){
        equipment.add(thing);
    }

}
