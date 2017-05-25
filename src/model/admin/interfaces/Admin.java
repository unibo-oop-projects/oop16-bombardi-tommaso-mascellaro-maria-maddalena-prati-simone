package model.admin.interfaces;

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
 * Interface for administrator model.
 */
public interface Admin extends Demo {

    /**
     * Login administrator.
     * 
     * @param username
     *              string which represents administrator's username
     * @param password
     *              string which represents administrator's password
     * @throws UnsupportedOperationException
     *              if username and password don't match any administrator
     */
    void loginAdmin(String username, String password) throws UnsupportedOperationException;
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
     *              integer which represents the number of objects
     * @return a string with the rounded price of the buy operation
     */
    String getBuyPrice(Object1 obj, int numObj);
    /**
     * Get rent price.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              integer which represents the number of objects
     * @param numDays
     *              integer which represents the duration of the rent (number of days)
     * @param season
     *              enum value which represents the season of the rent
     * @return a string with the rounded price of the rent operation
     */
    String getRentPrice(Object2 obj, int numObj, int numDays, Season season);
    /**
     * Get instructor price.
     * 
     * @param inst
     *              enum value which represents the instructor's lesson
     * @param numSkiers
     *              integer which represents the number of skiers at the lesson
     * @param season
     *              enum value which represents the season of the lesson
     * @return a string with the rounded price of the instructor operation
     */
    String getInstructorPrice(Instructor inst, int numSkiers, Season season);
    /**
     * Get skipass price.
     * 
     * @param skip
     *              enum value which represents the skipass
     * @param numObj
     *              integer which represents the number of skipass
     * @param season
     *              enum value which represents the season of the skipass
     * @return a string with the rounded price of the skipass operation
     */
    String getSkipassPrice(Skipass skip, int numObj, Season season);
    /**
     * Get storage price.
     * 
     * @param obj
     *              enum value which represents the object
     * @param numObj
     *              integer which represents the number of objects
     * @param numDays
     *              integer which represents the duration of the storage (number of days)
     * @return a string with the rounded price of the storage operation
     */
    String getStoragePrice(Object2 obj, int numObj, int numDays);


    /**
     * Add operations.
     * 
     * @param oper
     *              map with the operations to add
     */
    void addOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> oper);
    /**
     * Get operations.
     * 
     * @return a map with all the operations done
     */
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations();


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
    Pair<String, String> getOperationRoundedGain(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get total gain.
     * 
     * @return a pair with all store operation's proceeds and all store operation's gain
     */
    Pair<String, String> getTotalGain();

}
