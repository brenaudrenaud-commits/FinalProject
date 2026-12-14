package UnitTests;

import Model.User;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/*
test all user methods and login stuff (id, username and password, role (admin & borrower) and is admin boolean values
 */

public class UserTest {
    @Test
    public void testUserId(){
        User u = new User(1, "testUser", "testHash", "BORROWER");
        assertEquals(1, u.getUserId());
    }

    @Test
    public void testUsername(){
        User u = new User(1, "testUser", "testHash", "BORROWER");
        assertEquals("testUser", u.getUsername());
    }

    @Test
    public void testPasswordHash(){
        User u = new User(1, "testUser", "testHash", "BORROWER");
        assertEquals("testHash", u.getPasswordHash());
    }

    @Test
    public void testAdminRole(){
        User u = new User(1, "testUser", "testHash", "ADMIN");
        assertEquals(User.Role.ADMIN, u.getRole());
    }

    @Test
    public void testBorrowerRole(){
        User u = new User(1, "testUser", "testHash", "BORROWER");
        assertEquals(User.Role.BORROWER, u.getRole());
    }

    @Test
    public void testIsAdmin(){
        User u = new User(1, "testUser", "testHash", "ADMIN");
        assertEquals(true, u.getIsAdmin());
    }

    @Test
    public void testIsNotAdmin(){
        User u = new User(1, "testUser", "testHash", "BORROWER");
        assertEquals(false, u.getIsAdmin());
    }

}
