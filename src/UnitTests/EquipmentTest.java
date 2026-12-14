package UnitTests;

import Model.Equipment;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class EquipmentTest {

    //this tests covers both available and unavailable becasue if it works one way it has to work the other way
    //also by setting available to true then false I test the most recent setter gets updated
    @Test
    public void testUnavailable(){
        Equipment e = new Equipment("drill");
        e.setAvailable(true);
        e.setAvailable(false);
        assertEquals(false, e.isAvailable());
    }

    @Test
    public void testCheckedOut(){
        Equipment e = new Equipment("drill");
        e.setCheckedOut(false);
        e.setCheckedOut(true);
        assertEquals(true, e.isCheckedOut());
    }

    @Test
    public void testNotCheckedOut(){
        Equipment e = new Equipment("drill");
        e.setCheckedOut(true);
        e.setCheckedOut(false);
        assertEquals(false, e.isCheckedOut());
    }

    @Test
    public void testCheckOutDate(){
        Equipment e = new Equipment("drill");
        e.setCheckOutDate("2026-12-13");
        assertEquals("2026-12-13", e.getCheckOutDate());
    }

    @Test
    public void testNullCheckOutDate(){
        Equipment e = new Equipment("drill");
        e.setCheckOutDate("2026-12-13");
        e.setCheckOutDate(null);
        assertEquals(null, e.getCheckOutDate());
    }

    @Test
    public void testReturnDate(){
        Equipment e = new Equipment("drill");
        e.setReturnDate("2026-12-15");
        assertEquals("2026-12-15", e.getReturnDate());
    }

    @Test
    public void testNullReturnDate(){
        Equipment e = new Equipment("drill");
        e.setReturnDate("2026-12-15");
        e.setReturnDate(null);
        assertEquals(null, e.getReturnDate());
    }


}
