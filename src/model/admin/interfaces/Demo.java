package model.admin.interfaces;

import java.util.Map;

import model.admin.Pair;
import model.admin.enums.Operation;

/**
 * Interface for demo implementation.
 */
public interface Demo {

    /**
     * Get demo administrators.
     * 
     * @return administrators to initialize the application
     */
    Map<Pair<String, String>, Pair<String, String>> demoAdmins();
    /**
     * Get demo users.
     * 
     * @return users to initialize the application
     */
    Map<Pair<String, String>, Pair<String, String>> demoUsers();
    /**
     * Get demo operations.
     * 
     * @return operations to initialize the application
     */
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> demoOperations();

}
