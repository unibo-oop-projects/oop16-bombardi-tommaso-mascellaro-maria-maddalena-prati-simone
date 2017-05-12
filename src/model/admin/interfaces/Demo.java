package model.admin.interfaces;

import java.util.Map;

import model.admin.Pair;
import model.admin.enums.Operation;

public interface Demo {

    /**
     * 
     * @return
     */
    Map<Pair<String, String>, Pair<String, String>> demoAdmins();
    /**
     * 
     * @return
     */
    Map<Pair<String, String>, Pair<String, String>> demoUsers();
    /**
     * 
     * @return
     */
    Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> demoOperations();

}
