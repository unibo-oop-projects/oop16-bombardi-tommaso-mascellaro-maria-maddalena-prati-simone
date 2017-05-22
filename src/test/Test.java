package test;
//CHECKSTYLE:OFF
import static org.junit.Assert.*;

import java.util.*;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

/**
 * 
 */
public class Test {

    /**
     * test login methods.
     */
    @org.junit.Test
    public void testLogin() {
        // Istanzio la classe user
        final Controller ci = new ControllerImpl();

        //----------LOGIN ADMIN----------
        //login with correct admin
        ci.loginAdmin("simo96", "96simo");
        assertEquals(ci.getCurrentAdmin(), Optional.of("Simone Prati"));
        //test logout admin
        ci.logoutAdmin();
        assertEquals(ci.getCurrentAdmin(), Optional.empty());
        //login with wrong admin
        try {
            ci.loginAdmin("Triss", "redhead");
            fail("cannot login with a admin that is not present in demo");
        } catch (UnsupportedOperationException e) {}
        catch (Exception e) {
            fail("should throw an UnsupportedOperationException, not a " + e.getClass());
        }

        //----------LOGIN USER----------
        //register a correct new user
        ci.registerUser("witcher", "killuall", "Geralt", "of Rivia");
        assertEquals(ci.getCurrentUser(), Optional.of("Geralt of Rivia"));
        //test logout user
        ci.logoutUser();
        assertEquals(ci.getCurrentUser(), Optional.empty());
        //register an already existing user
        try {
            ci.registerUser("witcher", "killuall", "Geralt", "of Rivia");
            fail("cannot use an olready existing username");
        } catch (IllegalStateException e) {}
        catch (Exception e) {
            fail("should throw an IllegalStateException, not a " + e.getClass());
        }
        assertEquals(ci.getCurrentUser(), Optional.empty());
        //login with a correct user
        ci.loginUser("anto63", "63anto");
        assertEquals(ci.getCurrentUser(), Optional.of("Antonio Bianchi"));
        ci.logoutUser();
        assertEquals(ci.getCurrentUser(), Optional.empty());
        //login with a no existing user
        try {
            ci.loginUser("Yennefer", "magic");
            fail("this user is not registered");
        } catch (UnsupportedOperationException e) {}
        catch (Exception e) {
            fail("should throw an UnsupportedOperationException, not a " + e.getClass());
        }
        assertEquals(ci.getCurrentUser(), Optional.empty());
        ci.resetApplication();
    }

    /**
     * test cart methods.
     */
    @org.junit.Test
    public void testCart() {
        // Istanzio la classe user
        final Controller ci = new ControllerImpl();

        //buy an object
        ci.addBuyObject(Object1.GLOVES, "5");
        //test buyObject checks
        try {
            ci.addBuyObject(Object1.GLOVES, "11");
            fail("cannot add more then 10 objects");
        } catch (IllegalArgumentException e) {}
        catch (Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }
        assertEquals(ci.getCart().keySet().size(), 1);
        //test if total price is correct
        assertEquals(ci.getCartPrice(), "99,50");

        //rent an object
        ci.addRentObject(Object2.SKIS, "3", "1", Season.MID_SEASON);
        //test rentObject checks
        try {
            ci.addRentObject(Object2.SKIS, "11", "4", Season.MID_SEASON);
            fail("cannot add more then 10 objects");
            ci.addRentObject(Object2.SKIS, "3", "21", Season.MID_SEASON);
            fail("cannot rent for more then 20 days");
        } catch (IllegalArgumentException e) {}
        catch (Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }
        assertEquals(ci.getCart().keySet().size(), 2);
        //test if total price is correct
        assertEquals(ci.getCartPrice(), "174,50");

        //deposit an object
        ci.addStorage(Object2.HELMET, "3", "1");
        //test storage checks
        try {
            ci.addStorage(Object2.HELMET, "11", "4");
            fail("cannot add more then 10 objects");
            ci.addStorage(Object2.HELMET, "3", "21");
            fail("cannot rent for more then 20 days");
        } catch (IllegalArgumentException e) {}
        catch (Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }
        assertEquals(ci.getCart().keySet().size(), 3);
        //test if total price is correct
        assertEquals(ci.getCartPrice(), "177,50");

        //buying a skipass
        ci.addSkipass(Skipass.ONE_DAY, "2", Season.MID_SEASON);
        //test buy skipass checks
        try {
            ci.addSkipass(Skipass.ONE_DAY, "11", Season.MID_SEASON);
            fail("cannot add more then 10 objects");
        } catch (IllegalArgumentException e) {}
        catch (Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }
        assertEquals(ci.getCart().keySet().size(), 4);
        //test if total price is correct
        assertEquals(ci.getCartPrice(), "257,50");

        //book a lesson with an instructor
        ci.addInstructor(Instructor.SKI_1HOUR, "1", Season.MID_SEASON);
        //test addInstructor checks
        try {
            ci.addInstructor(Instructor.SKI_1HOUR, "5", Season.MID_SEASON);
            fail("cannot book a lesson for more than 4 students");
        } catch (IllegalArgumentException e) {}
        catch (Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }
        assertEquals(ci.getCart().keySet().size(), 5);
        //test if total price is correct
        assertEquals(ci.getCartPrice(), "287,50");

        //test remove operation
        ci.removeOperation("2");
        assertEquals(ci.getCart().keySet().size(), 4);
        ci.removeOperation("2");
        assertEquals(ci.getCart().keySet().size(), 3);
        //try to remove an operation 
        try {
            ci.removeOperation("4");
            fail("cannot remove the fourth operation, it does not exist");
        } catch (IllegalArgumentException e) {}
        catch (Exception e) {
            fail("should throw an IllegalArgumentException, not a " + e.getClass());
        }
 
        //test emptyCart
        ci.removeAllOperations();
        assertEquals(ci.getCart().keySet().size(), 0);
    }
}
//CHECKSTYLE:ON