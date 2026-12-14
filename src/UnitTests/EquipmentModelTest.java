package UnitTests;

import Model.Equipment;
import Model.EquipmentModel;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

/*
test all methods in equipmentModel I didnt make a test database so i am testing on my equipment database so I added test before each name to differentiate
(insert, viewAllEquipment, view all available, edit, and remove)
 */

public class EquipmentModelTest {

    @Test
    public void testInsertEquipment(){
        EquipmentModel model = new EquipmentModel();
        Equipment e = new Equipment("testDrill");

        model.insertEquipment(e);

        ArrayList<Equipment> list = model.viewAllEquipment();

        boolean found = false;

        for (Equipment item : list){
            if (item.getName().equals("testDrill")){
                found = true;
            }
        }

        assertEquals(true, found);
    }

    @Test
    public void testViewAllEquipment(){
        EquipmentModel model = new EquipmentModel();

        ArrayList<Equipment> list = model.viewAllEquipment();

        assertNotNull(list);
    }

    @Test
    public void testViewAvailable(){
        EquipmentModel model = new EquipmentModel();

        ArrayList<Equipment> list = model.viewAvailable();

        for (Equipment e : list){
            assertEquals(true, e.isAvailable());
        }
    }

    @Test
    public void testEditEquipment(){
        EquipmentModel model = new EquipmentModel();
        model.insertEquipment(new Equipment("testHammer"));

        for (Equipment e : model.viewAllEquipment()){
            if (e.getName().equals("testHammer")){
                model.editEquipment(e.getEquipmentId(), "updatedHammer");

                boolean found = false;

                for (Equipment item : model.viewAllEquipment()){
                    if (item.getEquipmentId() == e.getEquipmentId()){
                        assertEquals("updatedHammer", item.getName());
                        found = true;
                    }
                }

                assertEquals(true, found);
                return;
            }
        }
    }

    @Test
    public void testRemoveEquipment(){
        EquipmentModel model = new EquipmentModel();
        model.insertEquipment(new Equipment("testSaw"));

        for (Equipment e : model.viewAllEquipment()){
            if (e.getName().equals("testSaw")){
                int equipmentId = e.getEquipmentId();

                model.removeEquipment(equipmentId);

                for (Equipment item : model.viewAllEquipment()){
                    assertNotEquals(equipmentId, item.getEquipmentId());
                }

                return;
            }
        }
    }

}
