import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import static java.time.LocalTime.now;

public class EquipmentModel {

    private static Connection connection;

    public EquipmentModel() {
        try {
            connection = EquipmentDatabaseConnection.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException("Could not initialize database", e);
        }
    }

    private ArrayList<Equipment> checkedOutEquipment = new ArrayList<Equipment>();

    public ArrayList<Equipment> getCheckedOutEquipment() {
        return checkedOutEquipment;
    }

    //method to check out equipment
    public void checkOutEquipment(String getName){
        //checkedOutEquipment.add(item);

        for (Equipment e : checkedOutEquipment) {
            if (getName.equals(e.getName())){
                e.setCheckedOut(true);
                e.setAvailable(false);
                e.setCheckOutDate(String.valueOf(LocalDate.now()));
                System.out.println(e.getName() + " Checked Out On: " + e.getCheckOutDate() + " Availability Status: " + e.available);
            }
        }

        //size() starts at 1 so you must -1 to get in bounds
        for (int i = 0; i <= checkedOutEquipment.size() -1; i++) {
            System.out.println("Item name: " + checkedOutEquipment.get(i).getName() + " " + checkedOutEquipment.get(i).isCheckedOut());
        }
    }


    //method to return equipment
    public void returnEquipment(String getName) {

        for (Equipment e : checkedOutEquipment) {
            if (getName.equals(e.getName())){
                e.setCheckedOut(false);
                e.setAvailable(true);
                e.setReturnDate(String.valueOf(LocalDate.now()));
                System.out.println(e.getName() + " Returned On: " + e.getReturnDate() + " Availability Status: " + e.available);
            }
        }

        //size() starts at 1 so you must -1 to stay in bounds
        for (int i = 0; i <= checkedOutEquipment.size() -1; i++) {
            System.out.println("Item name: " + checkedOutEquipment.get(i).getName() + " " + checkedOutEquipment.get(i).isCheckedOut());
        }
    }

    public void addEquipment(Equipment item) {
        checkedOutEquipment.add(item);
    }
}
