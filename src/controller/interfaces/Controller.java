package controller.interfaces;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

/**
 * Interface for controller.
 */
public interface Controller {

    /**
     * Login administrator.
     * 
     * @param username
     *              string which represents administrator's username
     * @param password
     *              string which represents administrator's password
     * @throws IllegalArgumentException
     *              if username and password aren't both valid (strings from 5 to 8 characters)
     * @throws UnsupportedOperationException
     *              if username and password don't match any administrator
     */
    void loginAdmin(String username, String password) throws IllegalArgumentException, UnsupportedOperationException;
    /**
     * Logout administrator.
     */
    void logoutAdmin();
    /**
     * Get current administrator.
     * 
     * @return an optional
     *              empty if there isn't a logged administrator
     *              with a string which represents administrator's name and surname if he is logged
     */
    Optional<String> getCurrentAdmin();
    /**
     * Login user.
     * 
     * @param username
     *              string which represents user's username
     * @param password
     *              string which represents user's password
     * @throws IllegalArgumentException
     *              if username and password aren't both valid (strings from 5 to 8 characters)
     * @throws UnsupportedOperationException
     *              if username and password don't match any user
     */
    void loginUser(String username, String password) throws IllegalArgumentException, UnsupportedOperationException;
    /**
     * Logout user.
     */
    void logoutUser();
    /**
     * Get current user.
     * 
     * @return an optional
     *              empty if there isn't a logged user
     *              with a string which represents user's name and surname if he is logged
     */
    Optional<String> getCurrentUser();


    /**
     * Get all objects for buy operations.
     * 
     * @return a set with all products available for buy operations (enum values) in alphabetical order
     */
    Set<Object1> getBuyObjects();
    /**
     * Get all objects for rent or storage operations.
     * 
     * @return a set with all products available for rent or storage operations (enum values) in alphabetical order
     */
    Set<Object2> getRentAndStorageObjects();
    /**
     * Get all available instructor's lessons.
     * 
     * @return a set with all available instructor's lessons (enum values) ordered by duration
     */
    Set<Instructor> getInstructors();
    /**
     * Get all available skipass.
     * 
     * @return a set with all available skipass (enum values) ordered by duration
     */
    Set<Skipass> getSkipass();
    /**
     * Get all seasons.
     * 
     * @return a set with all seasons (enum values) ordered by importance
     */
    Set<Season> getSeasons();
    /**
     * Get all types of operation.
     * 
     * @return a set with all types of operation (enum values) in alphabetical order
     */
    Set<Operation> getOperationTypes();


    /**
     * Get instructor.
     * 
     * @param description
     *              string which represents the description of the instructor
     * @return an enum value which represents the instructor
     * @throws IllegalArgumentException
     *              if the description doesn't match any instructor
     */
    Instructor getInstructor(String description) throws IllegalArgumentException;
    /**
     * Get skipass.
     * 
     * @param description
     *              string which represents the description of the skipass
     * @return an enum value which represents the skipass
     * @throws IllegalArgumentException
     *              if the description doesn't match any skipass
     */
    Skipass getSkipass(String description) throws IllegalArgumentException;
    /**
     * Get season.
     * 
     * @param period
     *              string which represents the description of the season
     * @return an enum value which represents the season
     * @throws IllegalArgumentException
     *              if the period doesn't match any season
     */
    Season getSeason(String period) throws IllegalArgumentException;
    /**
     * Get operation type.
     * 
     * @param description
     *              string which represents the description of the operation type
     * @return an enum value which represents the operation type
     * @throws IllegalArgumentException
     *              if the description doesn't match any operation type
     */
    Operation getOperationType(String description) throws IllegalArgumentException;


    /**
     * Get buy price.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              string which represents the number of objects
     * @return a string with the rounded price of the buy operation
     * @throws IllegalArgumentException
     *              if the string which represents the number of objects is not valid
     */
    String getBuyPrice(Object1 obj, String numObj) throws IllegalArgumentException;
     /**
      * Get rent price.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              string which represents the number of objects
     * @param numDays
     *              string which represents the duration of the rent (number of days)
     * @param season
     *              enum value which represents the season of the rent
     * @return a string with the rounded price of the rent operation
     * @throws IllegalArgumentException
     *              if the string which represents the number of objects and the one which represents the number of days aren't both valid
     */
    String getRentPrice(Object2 obj, String numObj, String numDays, Season season) throws IllegalArgumentException;
    /**
     * Get instructor price.
     * 
     * @param inst
     *              enum value which represents the instructor's lesson
     * @param numSkiers
     *              string which represents the number of skiers at the lesson
     * @param season
     *              enum value which represents the season of the lesson
     * @return a string with the rounded price of the instructor operation
     * @throws IllegalArgumentException
     *              if the string which represents the number of skiers is not valid
     */
    String getInstructorPrice(Instructor inst, String numSkiers, Season season) throws IllegalArgumentException;
    /**
     * Get skipass price.
     * 
     * @param skip
     *              enum value which represents the skipass
     * @param numObj
     *              string which represents the number of skipass
     * @param season
     *              enum value which represents the season of the skipass
     * @return a string with the rounded price of the skipass operation
     * @throws IllegalArgumentException
     *              if the string which represents the number of skipass is not valid
     */
    String getSkipassPrice(Skipass skip, String numObj, Season season) throws IllegalArgumentException;
    /**
     * Get storage price.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              string which represents the number of objects
     * @param numDays
     *              string which represents the duration of the storage (number of days)
     * @return a string with the rounded price of the storage operation
     * @throws IllegalArgumentException
     *              if the string which represents the number of objects and the one which represents the number of days aren't both valid
     */
    String getStoragePrice(Object2 obj, String numObj, String numDays) throws IllegalArgumentException;


    /**
     * Add buy object.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              string which represents the number of objects
     * @throws IllegalArgumentException
     *              if the string which represents the number of objects is not valid
     */
    void addBuyObject(Object1 obj, String numObj) throws IllegalArgumentException; 
    /**
     * Add rent object.
     * 
     * @param obj
    *              enum value which represents the object
     * @param numObj
    *              string which represents the number of objects
     * @param numDays
    *              string which represents the duration of the rent (number of days)
     * @param season
    *              enum value which represents the season of the rent
     * @throws IllegalArgumentException
    *              if the string which represents the number of objects and the one which represents the number of days aren't both valid
     */
    void addRentObject(Object2 obj, String numObj, String numDays, Season season) throws IllegalArgumentException;
    /**
     * Add instructor's lesson.
     * 
     * @param type
     *              enum value which represents the instructor's lesson
     * @param numStudents
     *              string which represents the number of skiers at the lesson
     * @param season
     *              enum value which represents the season of the lesson
     * @throws IllegalArgumentException
     *              if the string which represents the number of skiers is not valid
     */
    void addInstructor(Instructor type, String numStudents, Season season) throws IllegalArgumentException;
    /**
     * Add skipass.
     * 
     * @param type
     *              enum value which represents the skipass
     * @param numObj
     *              string which represents the number of skipass
     * @param season
     *              enum value which represents the season of the skipass
     * @throws IllegalArgumentException
     *              if the string which represents the number of skipass is not valid
     */
    void addSkipass(Skipass type, String numObj, Season season) throws IllegalArgumentException;
    /**
     * Add storage object.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              string which represents the number of objects
     * @param numDays
     *              string which represents the duration of the storage (number of days)
     * @throws IllegalArgumentException
     *              if the string which represents the number of objects and the one which represents the number of days aren't both valid
     */
    void addStorage(Object2 obj, String numObj, String numDays) throws IllegalArgumentException;


    /**
     * Get cart.
     * 
     * @return a map with all cart operations
     */
    Map<Integer, Pair<String, Pair<String, String>>> getCart();
    /**
     * Get cart price.
     * 
     * @return a string with the rounded price of all cart operations
     */
    String getCartPrice();
    /**
     * Remove operation from cart.
     * 
     * @param index
     *              string which represents the index of the operation that must be removed
     * @throws IllegalArgumentException
     *              if the input string doesn't represent a valid index
     */
    void removeOperation(String index) throws IllegalArgumentException;
    /**
     * Remove all operations from cart.
     */
    void removeAllOperations();
    /**
     * Pay with a credit card.
     * 
     * @param owner
     *              string which represents the owner of the credit card
     * @param code
     *              string which represents the credit card code
     * @param date
     *              string which represents the expiration date of the credit card
     * @param cvc
     *              string which represents the cvc of the credit card
     * @throws IllegalArgumentException
     *              if the input informations of the credit card aren't all valid
     */
    void pay(String owner, String code, String date, String cvc) throws IllegalArgumentException;


    /**
     * Complete operations.
     * 
     * @throws UnsupportedOperationException
     *              if an error occurs while writing new operations on database file
     */
    void completeOperations() throws UnsupportedOperationException;
    /**
     * Register user.
     * 
     * @param username
    *              string which represents user's username
     * @param password
    *              string which represents user's password
     * @param name
    *              string which represents user's name
     * @param surname
    *              string which represents user's surname
     * @throws IllegalArgumentException
     *              if the input informations of the user aren't all valid
     * @throws IllegalStateException
     *              if username and password match a user that already exists
     * @throws UnsupportedOperationException
     *              if an error occurs while writing new user on database file
     */
    void registerUser(String username, String password, String name, String surname)
            throws IllegalArgumentException, IllegalStateException, UnsupportedOperationException;
    /**
     * Reset application.
     * 
     * @throws UnsupportedOperationException
     *              if an error occurs while writing demo operations or users on database file
     */
    void resetApplication() throws UnsupportedOperationException;


    /**
     * Get all operations.
     * 
     * @return an ordered set with the keys of all the operations done in the store
     */
    Set<Pair<Integer, String>> getAllOperations();
    /**
     * Get user operations.
     * 
     * @param user
     *              string which represents the user who did the operations
     * @return an ordered set with the keys of all the operations done in the store by this user
     */
    Set<Pair<Integer, String>> getUserOperations(String user);
    /**
     * Get type operations.
     * 
     * @param type
     *              enum value which represents the type of the operations
     * @return an ordered set with the keys of all the operations of this type done in the store
     */
    Set<Pair<Integer, String>> getTypeOperations(Operation type);
    /**
     * Get user and type operations.
     * 
     * @param user
     *              string which represents the user who did the operations
     * @param type
     *              enum value which represents the type of the operations
     * @return an ordered set with the keys of all the operations of this type done in the store by this user
     */
    Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);


    /**
     * Get operation description.
     * 
     * @param operation
     *              key of the operation
     * @return a string with the description of the operation
     * @throws IllegalArgumentException
     *              if the key doesn't match any operation done in the store
     */
    String getOperationDescription(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get operation detail.
     * 
     * @param operation
     *              key of the operation
     * @return a string with the detail of the operation
     * @throws IllegalArgumentException
     *              if the key doesn't match any operation done in the store
     */
    String getOperationDetail(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get operation gain.
     * 
     * @param operation
     *              key of the operation
     * @return a pair with operation's proceeds and operation's gain
     * @throws IllegalArgumentException
     *              if the key doesn't match any operation done in the store
     */
    Pair<String, String> getOperationGain(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get total gain.
     * 
     * @return a pair with all store operation's proceeds and all store operation's gain
     */
    Pair<String, String> getTotalGain();

}
