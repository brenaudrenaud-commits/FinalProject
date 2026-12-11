import java.time.LocalDate;
import java.util.ArrayList;

import static java.time.LocalTime.now;

public class EquipmentModel {

    private Database database;

    public EquipmentModel() {
        database = new Database();
    }

    //private static ArrayList<Equipment> checkedOutEquipment = new ArrayList<Equipment>();


    //method to check out equipment
    public void checkOutEquipment(String getName){
        //checkedOutEquipment.add(item);
        //create temp array list
        ArrayList<Equipment> list = database.getAllEquipment();
        //call select statement to get information


        for (Equipment e : list) {
            if (e.available && getName.equals(e.getName())){
                e.setCheckedOut(true);
                e.setAvailable(false);
                e.setCheckOutDate(String.valueOf(LocalDate.now()));

                //call database UPDATE sql passing e so we get current equipment
                database.updateEquipment(e);

                System.out.println(e.getName() + " Checked Out On: " + e.getCheckOutDate() + " Availability Status: " + e.available);
            }
        }

        /*
        //size() starts at 1 so you must -1 to get in bounds
        for (int i = 0; i <= list.size() -1; i++) {
            System.out.println("Item name: " + list.get(i).getName() + " CheckedOut: " + list.get(i).isCheckedOut());
        }*/
    }


    //method to return equipment
    public void returnEquipment(String getName) {

        ArrayList<Equipment> list = database.getAllEquipment();

        for (Equipment e : list) {
            if (!e.available && getName.equals(e.getName())){
                e.setCheckedOut(false);
                e.setAvailable(true);
                e.setCheckOutDate(null); //reset day to null
                e.setReturnDate(String.valueOf(LocalDate.now()));

                database.updateEquipment(e);

                System.out.println(e.getName() + " Returned On: " + e.getReturnDate() + " Availability Status: " + e.available);
            }
        }

        /*
        //size() starts at 1 so you must -1 to stay in bounds
        for (int i = 0; i <= list.size() -1; i++) {
            System.out.println("Item name: " + list.get(i).getName() + " CheckedOut: " + list.get(i).isCheckedOut());
        }*/
    }

    //this will be insert statement
    public void addEquipment(Equipment item) {
        database.insertEquipment(item.getName());
    }

    public void viewCheckedOut(){

        ArrayList<Equipment> list = database.getAllEquipment();

        for (Equipment e : list) {
            if (!e.available) {
                for (int i = 0; i <= list.size() - 1; i++) {
                    System.out.println("Item name: " + list.get(i).getName() + " CheckedOut: " + list.get(i).isCheckedOut());
                }
            }
        }
    }

}
