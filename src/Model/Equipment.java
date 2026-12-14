package Model;

import java.util.ArrayList;


public class Equipment {
    public int equipmentId;
    private String checkOutDate;
    private boolean available;
    private String returnDate;
    private boolean checkedOut;
    private String name;


    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public Equipment(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCheckedOut(boolean checkedOut) {
        this.checkedOut = checkedOut;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public int getEquipmentId() {
        return equipmentId;
    }
}