import java.util.ArrayList;


public class Equipment {
    //declare variables
    String borrowers; //step 4
    String checkOutDate; //start 1
    String administrators;
    String customers;
    boolean available; //step 3
    String returnDate; //start 2
    String expectedReturnDate;
    boolean checkedOut;
    String name;

    //if checked out use boolean flag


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
}