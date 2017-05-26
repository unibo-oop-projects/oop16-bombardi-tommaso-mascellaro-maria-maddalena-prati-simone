package model.admin.interfaces;

import java.util.Map;
import java.util.Set;

import model.admin.Pair;
import model.admin.enums.Operation;

/**
 * Interface for administrator management.
 */
public interface Management {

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


    /**
     * Add operations.
     * 
     * @param oper
     *              map with the operations to add
     */
    void addOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> oper);
    /**
     * Reset operations.
     */
    void resetOperations();
    /**
     * Get operations.
     * 
     * @return a map with all the operations done
     */
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations();

}
