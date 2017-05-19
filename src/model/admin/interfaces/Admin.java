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
public interface Admin {

    /**
     * Login administrator.
     * 
     * @param username
     *              administrator's username
     * @param password
     *              administrator's password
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
     *              with administrator's name and surname (as a string) if he is logged
     */
    Optional<String> getCurrentAdmin();


    /**
     * Get all objects for buy operations.
     * 
     * @return a set with all products available for buy operations in alphabetical order
     */
    Set<Object1> getBuyObjects();
    /**
     * Get all objects for rent or storage operations.
     * 
     * @return a set with all products available for rent or storage operations in alphabetical order
     */
    Set<Object2> getRentAndStorageObjects();
    /**
     * Get all available instructor's lessons.
     * 
     * @return a set with all available instructor's lessons ordered by duration
     */
    Set<Instructor> getInstructors();
    /**
     * Get all available skipass.
     * 
     * @return a set with all available skipass ordered by duration
     */
    Set<Skipass> getSkipass();
    /**
     * Get all seasons.
     * 
     * @return a set with all seasons ordered by importance
     */
    Set<Season> getSeasons();
    /**
     * Get all types of operation.
     * 
     * @return a set with all types of operation in alphabetical order
     */
    Set<Operation> getOperationTypes();


    /**
     * Get instructor.
     * 
     * @param description
     *              description of the instructor
     * @return instructor
     * @throws IllegalArgumentException
     *              if the description doesn't match any instructor
     */
    Instructor getInstructor(String description) throws IllegalArgumentException;
    /**
     * Get skipass.
     * 
     * @param description
     *              description of the skipass
     * @return skipass
     * @throws IllegalArgumentException
     *              if the description doesn't match any skipass
     */
    Skipass getSkipass(String description) throws IllegalArgumentException;
    /**
     * Get season.
     * 
     * @param period
     *              period of the season
     * @return season
     * @throws IllegalArgumentException
     *              if the period doesn't match any season
     */
    Season getSeason(String period) throws IllegalArgumentException;
    /**
     * Get operation type.
     * 
     * @param description
     *              description of the operation type
     * @return operation type
     * @throws IllegalArgumentException
     *              if the description doesn't match any operation type
     */
    Operation getOperationType(String description) throws IllegalArgumentException;


    /**
     * Get buy price.
     * 
     * @param obj
     *              object
     * @param numObj
     *              number of objects
     * @return price of the buy operation
     */
    String getBuyPrice(Object1 obj, int numObj);
    /**
     * Get rent price.
     * 
     * @param obj
     *              object
     * @param numObj
     *              number of objects
     * @param numDays
     *              duration of the rent (number of days)
     * @param season
     *              season of the rent
     * @return price of the rent operation
     */
    String getRentPrice(Object2 obj, int numObj, int numDays, Season season);
    /**
     * Get instructor price.
     * 
     * @param inst
     *              instructor's lesson
     * @param numSkiers
     *              number of skiers at the lesson
     * @param season
     *              season of the lesson
     * @return price of the instructor operation
     */
    String getInstructorPrice(Instructor inst, int numSkiers, Season season);
    /**
     * Get skipass price.
     * 
     * @param skip
     *              skipass
     * @param numObj
     *              number of skipass
     * @param season
     *              season of the skipass
     * @return price of the skipass operation
     */
    String getSkipassPrice(Skipass skip, int numObj, Season season);
    /**
     * Get storage price.
     * 
     * @param obj
     *              object
     * @param numObj
     *              number of objects
     * @param numDays
     *              duration of the storage (number of days)
     * @return price of the storage operation
     */
    String getStoragePrice(Object2 obj, int numObj, int numDays);


    /**
     * Add operations.
     * 
     * @param oper
     *              map of operations to add
     */
    void addOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> oper);
    /**
     * Get operations.
     * 
     * @return map with all the operations done
     */
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations();


    /**
     * Get all operations.
     * 
     * @return keys of all the operations done in the store
     */
    Set<Pair<Integer, String>> getAllOperations();
    /**
     * Get user operations.
     * 
     * @param user
     *              user who did the operations
     * @return keys of all the operations done in the store by this user
     */
    Set<Pair<Integer, String>> getUserOperations(String user);
    /**
     * Get type operations.
     * 
     * @param type
     *              type of the operations
     * @return keys of all the operations of this type done in the store
     */
    Set<Pair<Integer, String>> getTypeOperations(Operation type);
    /**
     * Get user and type operations.
     * 
     * @param user
     *              user who did the operations
     * @param type
     *              type of the operations
     * @return keys of all the operations of this type done in the store by this user
     */
    Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);

 
    /**
     * Get operation description.
     * 
     * @param operation
     *              key of the operation
     * @return description of the operation
     * @throws IllegalArgumentException
     *              if the key doesn't match any operation done in the store
     */
    String getOperationDescription(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get operation detail.
     * 
     * @param operation
     *              key of the operation
     * @return detail of the operation
     * @throws IllegalArgumentException
     *              if the key doesn't match any operation done in the store
     */
    String getOperationDetail(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get operation gain.
     * 
     * @param operation
     *              key of the operation
     * @return pair with operation's proceeds and operation's gain
     * @throws IllegalArgumentException
     *              if the key doesn't match any operation done in the store
     */
    Pair<String, String> getOperationRoundedGain(Pair<Integer, String> operation) throws IllegalArgumentException;
    /**
     * Get total gain.
     * 
     * @return pair with all store operation's proceeds and all store operation's gain
     */
    Pair<String, String> getTotalGain();

}
