package model.user.interfaces;

import java.util.Map;
import java.util.Optional;

import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
/**
 * 
 */
public interface User {

    //USER
    /**
     * 
     * @param savedOps is the number of operation saved in the history map
     * @return map of operations completed by the user
     */
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(int savedOps);

    //USER LOGIN
    /**
     * register a new user.
     * @param username username chosen by user who want to register
     * @param password password chosen by user who want to register
     * @param name name of user who want to register
     * @param surname surname of user who want to register
     * @throws IllegalStateException if the username chosen already exists
     */
    void register(String username, String password, String name, String surname) throws IllegalStateException;
    /**
     * @param username user input in login panel
     * @param password password input in login panel
     * @throws UnsupportedOperationException if login credentials are wrong
     */
    void checkLogin(String username, String password) throws UnsupportedOperationException;
    /**
     * get the current user logged.
     * @return an optional with the user that is logged-in now
     */
    Optional<String> getLoggedUserName();
    /**
     * set the current user logged to empty.
     */
    void logout();

    //MEMORIZZAZIONE UTENTI
    /**
     * import users saved on a file.
     * @param users map of users saved on a file
     */
    void addUsers(Map<Pair<String, String>, Pair<String, String>> users);
    /**
     * @return the map of users registered
     */
    Map<Pair<String, String>, Pair<String, String>> getUsers();

    //SHOPPING CART
    /**
     * buy an object.
     * @param quantity number of object that user want to buy
     * @param obj which object user want to buy
     */
    void buyProduct(int quantity, Object1 obj);
    /**
     * rent an object.
     * @param quantity number of object that user want to rent
     * @param obj which object user want to deposit
     * @param duration duration of the rent
     * @param season the season chosen by user
     */
    void rentProduct(int quantity, Object2 obj, int duration, Season season);
    /**
     * deposit an object.
     * @param numObj number of objects that user want to deposit in storage
     * @param duration duration of the deposit
     * @param obj which object user want to deposit
     */
    void depositProduct(int numObj, int duration, Object2 obj);
    /**
     * book a lesson.
     * @param numStudents number of students who want to join the lesson
     * @param season the season chosen by user
     * @param instructor type of instructor chosen by user
     */
    void bookLesson(int numStudents, Season season, Instructor instructor);
    /**
     * buy a Skipass.
     * @param quantity number of Skipass 
     * @param skipass type of Skipass chosen by user
     * @param season the season chosen by user
     */
    void buySkiPass(int quantity, Skipass skipass, Season season);
    /**
     * @param index of the operation to delete
     * @throws IllegalArgumentException if the index is higher of the cart dimension
     */
    void removeFromCart(int index) throws IllegalArgumentException;
    /**
     * remove all operation from cart.
     */
    void emptyCart();
    /**
     * @return the map contains descriptions of the operations in the cart
     */
    Map<Integer, Pair<String, Pair<String, String>>> getCartDetails();
    /**
     * @return the total price of the operations in the cart
     */
    String getCartTotalPrice();

    //PAYMENT
    /**
     * @param code of the credit card
     * @param date of expiration of the credit card
     * @throws IllegalArgumentException if the code or the expire date are wrong
     */
    void checkPayment(String code, String date) throws IllegalArgumentException;
}
