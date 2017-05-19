package model.admin;

import java.util.HashMap;
import java.util.Map;

import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.admin.interfaces.Demo;

/**
 * Demo implementation.
 */
public class DemoImpl implements Demo {

    @Override
    public Map<Pair<String, String>, Pair<String, String>> demoAdmins() {
        Map<Pair<String, String>, Pair<String, String>> admins = new HashMap<>();
        admins.put(new Pair<String, String>("tommi96", "96tommi"),  new Pair<String, String>("Tommaso", "Bombardi"));
        admins.put(new Pair<String, String>("meri96", "96meri"),  new Pair<String, String>("Maria Maddalena", "Mascellaro"));
        admins.put(new Pair<String, String>("simo96", "96simo"),  new Pair<String, String>("Simone", "Prati"));
        return admins;
    }

    @Override
    public Map<Pair<String, String>, Pair<String, String>> demoUsers() {
        Map<Pair<String, String>, Pair<String, String>> users = new HashMap<>();
        users.put(new Pair<String, String>("anto63", "63anto"), new Pair<String, String>("Antonio", "Bianchi"));
        users.put(new Pair<String, String>("laura90", "90laura"), new Pair<String, String>("Laura", "Fabbri"));
        users.put(new Pair<String, String>("mario78", "78mario"), new Pair<String, String>("Mario", "Neri"));
        users.put(new Pair<String, String>("robi85", "85robi"), new Pair<String, String>("Roberto", "Rossi"));
        return users;
    }

    @Override
    public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> demoOperations() {
        int numOp = 0;
        Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations = new HashMap<>();
        operations.put(new Pair<Integer, String>(numOp++, "anto63"), new Pair<Operation, Pair<Double, Double>>(Operation.BUY,
                new Pair<Double, Double>(Object1.SKI_BOOTS.getBuyPrice(2), Object1.SKI_BOOTS.getBuyPrice(1))));
        operations.put(new Pair<Integer, String>(numOp++, "laura90"), new Pair<Operation, Pair<Double, Double>>(Operation.RENT,
                new Pair<Double, Double>(Object2.SKIS.getRentPrice(1, 3, Season.MID_SEASON), Object2.SKIS.getRentPrice(1, 1, Season.MID_SEASON))));
        operations.put(new Pair<Integer, String>(numOp++, "mario78"), new Pair<Operation, Pair<Double, Double>>(Operation.SKIPASS,
                new Pair<Double, Double>(Skipass.TWO_DAYS.getPrice(2, Season.HIGH_SEASON), 2.00)));
        operations.put(new Pair<Integer, String>(numOp++, "robi85"), new Pair<Operation, Pair<Double, Double>>(Operation.STORAGE, 
                new Pair<Double, Double>(Object2.SNOWBOARD.getStoragePrice(3, 4), 4.0)));
        operations.put(new Pair<Integer, String>(numOp++, "anto63"), new Pair<Operation, Pair<Double, Double>>(Operation.INSTRUCTOR,
                new Pair<Double, Double>(Instructor.SKI_2HOURS.getPrice(1, Season.OFF_SEASON), 2.00)));
        operations.put(new Pair<Integer, String>(numOp++, "laura90"), new Pair<Operation, Pair<Double, Double>>(Operation.RENT,
                new Pair<Double, Double>(Object2.SKI_POLES.getRentPrice(2, 10, Season.HIGH_SEASON), Object2.SKI_POLES.getRentPrice(2, 1, Season.HIGH_SEASON))));
        operations.put(new Pair<Integer, String>(numOp++, "mario78"), new Pair<Operation, Pair<Double, Double>>(Operation.BUY, 
                new Pair<Double, Double>(Object1.HELMET.getBuyPrice(4), Object1.HELMET.getBuyPrice(1))));
        operations.put(new Pair<Integer, String>(numOp++, "robi85"), new Pair<Operation, Pair<Double, Double>>(Operation.SKIPASS,
                new Pair<Double, Double>(Skipass.HALF_DAY.getPrice(3, Season.OFF_SEASON), 0.5)));
        operations.put(new Pair<Integer, String>(numOp++, "anto63"), new Pair<Operation, Pair<Double, Double>>(Operation.INSTRUCTOR,
                new Pair<Double, Double>(Instructor.SNOWBOARD_1HOUR.getPrice(2, Season.MID_SEASON), 1.00)));
        operations.put(new Pair<Integer, String>(numOp++, "robi85"), new Pair<Operation, Pair<Double, Double>>(Operation.STORAGE, 
                new Pair<Double, Double>(Object2.SKIS.getStoragePrice(1, 3), 3.0)));
        return operations;
    }

}
