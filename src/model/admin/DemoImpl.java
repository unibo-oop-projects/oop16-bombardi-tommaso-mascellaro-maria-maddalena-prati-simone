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

public class DemoImpl implements Demo {
	
	public Map<Pair<String, String>, Pair<String, String>> demoAdmins() {
		Map<Pair<String, String>, Pair<String, String>> admins=new HashMap<>();
		admins.put(new Pair<String, String>("tommi96", "96tommi"),  new Pair<String, String>("Tommaso", "Bombardi"));
		admins.put(new Pair<String, String>("meri96", "96meri"),  new Pair<String, String>("Maria Maddalena", "Mascellaro"));
		admins.put(new Pair<String, String>("simo96", "96simo"),  new Pair<String, String>("Simone", "Prato"));
		return admins;
	}
	
	public Map<Pair<String, String>, Pair<String, String>> demoUsers() {
		Map<Pair<String, String>, Pair<String, String>> users=new HashMap<>();
		users.put(new Pair<String, String>("anto63", "63anto"), new Pair<String, String>("Antonio", "Bianchi"));
		users.put(new Pair<String, String>("laura90", "90laura"), new Pair<String, String>("Laura", "Fabbri"));
		users.put(new Pair<String, String>("mario78", "78mario"), new Pair<String, String>("Mario", "Neri"));
		users.put(new Pair<String, String>("robi85", "85robi"), new Pair<String, String>("Roberto", "Rossi"));
		return users;
	}
	
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> demoOperations() {
		Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations=new HashMap<>();
		operations.put(new Pair<Integer, String>(1, "anto63"), new Pair<Operation, Pair<Double,Double>>(Operation.BUY, 
				new Pair<Double, Double>(Object1.SKI_BOOTS.getObjectBuyPrice(2), Object1.SKI_BOOTS.getObjectBuyPrice(1))));
		operations.put(new Pair<Integer, String>(2, "laura90"), new Pair<Operation, Pair<Double,Double>>(Operation.RENT,
				new Pair<Double, Double>(Object2.SKIS.getObjectRentPrice(1, 5, Season.MID_SEASON), Object2.SKIS.getObjectRentPrice(1, 1, Season.MID_SEASON))));
		operations.put(new Pair<Integer, String>(3, "mario78"), new Pair<Operation, Pair<Double,Double>>(Operation.SKIPASS,
				new Pair<Double, Double>(Skipass.FIVE_DAYS.getSkipassPrice(2, Season.HIGH_SEASON), 5.0)));				
		operations.put(new Pair<Integer, String>(4, "robi85"), new Pair<Operation, Pair<Double,Double>>(Operation.STORAGE, 
				new Pair<Double, Double>(Object2.SNOWBOARD.getObjectStoragePrice(3, 7), 7.0)));		
		operations.put(new Pair<Integer, String>(5, "anto63"), new Pair<Operation, Pair<Double,Double>>(Operation.INSTRUCTOR,
				new Pair<Double, Double>(Instructor.SKI_2HOURS.getInstructorPrice(1, Season.OFF_SEASON), 2.00)));
		operations.put(new Pair<Integer, String>(6, "laura90"), new Pair<Operation, Pair<Double,Double>>(Operation.RENT,
				new Pair<Double, Double>(Object2.SKI_POLES.getObjectRentPrice(2, 10, Season.HIGH_SEASON), Object2.SKI_POLES.getObjectRentPrice(2, 1, Season.HIGH_SEASON))));
		operations.put(new Pair<Integer, String>(7, "mario78"), new Pair<Operation, Pair<Double,Double>>(Operation.BUY, 
				new Pair<Double, Double>(Object1.HELMET.getObjectBuyPrice(4), Object1.HELMET.getObjectBuyPrice(1))));
		operations.put(new Pair<Integer, String>(8, "robi85"), new Pair<Operation, Pair<Double,Double>>(Operation.SKIPASS,
				new Pair<Double, Double>(Skipass.HALF_DAY.getSkipassPrice(3, Season.OFF_SEASON), 0.5)));				
		operations.put(new Pair<Integer, String>(9, "anto63"), new Pair<Operation, Pair<Double,Double>>(Operation.INSTRUCTOR,
				new Pair<Double, Double>(Instructor.SNOWBOARD_1HOUR.getInstructorPrice(2, Season.MID_SEASON), 1.00)));
		operations.put(new Pair<Integer, String>(10, "robi85"), new Pair<Operation, Pair<Double,Double>>(Operation.STORAGE, 
				new Pair<Double, Double>(Object2.SKIS.getObjectStoragePrice(1, 13), 13.0)));
		return operations;
	}

}
