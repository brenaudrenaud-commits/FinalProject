import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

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

    //method to check out equipment
    public void checkOutEquipment(Equipment item){
        checkedOutEquipment.add(item);
        System.out.println("Items Checked Out: " + checkedOutEquipment.size());
    }

    //method to return equipment
    public boolean returnEquipment(Equipment item){

        if (checkedOutEquipment.size() <= 0){
            System.out.println("nothing to return");
            return false;
        }
            if (checkedOutEquipment.contains(item)){
                checkedOutEquipment.remove(item);
                System.out.println("(Return) Items left: " + checkedOutEquipment.size());
                return true;
            }
            return false;
    }

}
