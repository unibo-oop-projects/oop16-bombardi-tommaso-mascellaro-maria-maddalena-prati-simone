package model.admin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.admin.enums.Operation;
import model.admin.interfaces.Demo;

public class DemoImpl implements Demo {
	
	public List<Pair<String, String>> demoAdmins() {
		List<Pair<String, String>> admins=new ArrayList<>();
		admins.add(new Pair<String, String>("mario78", "78mario"));
		admins.add(new Pair<String, String>("laura90", "90laura"));
		admins.add(new Pair<String, String>("andrea85", "85andrea"));
		admins.add(new Pair<String, String>("tommi96", "96tommi"));
		return admins;
	}
	
	public Map<Pair<String, String>, Pair<String, String>> demoUsers() {
		Map<Pair<String, String>, Pair<String, String>> users=new HashMap<>();
		users.put(new Pair<String, String>("anto63", "63anto"), new Pair<String, String>("Antonio", "Saluta"));
		users.put(new Pair<String, String>("meri91", "91meri"), new Pair<String, String>("Maria", "Mascellaro"));
		users.put(new Pair<String, String>("simo96", "96simo"), new Pair<String, String>("Simone", "Prati"));		
		return users;
	}
	
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> demoOperations() {
		Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations=new HashMap<>();
		operations.put(new Pair<Integer, String>(1, "anto63"), new Pair<Operation, Pair<Double,Double>>(Operation.INSTRUCTOR, new Pair<>(50.00, 2.00)));
		operations.put(new Pair<Integer, String>(2, "meri91"), new Pair<Operation, Pair<Double,Double>>(Operation.STORAGE, new Pair<>(32.50, 10.00)));
		operations.put(new Pair<Integer, String>(3, "meri91"), new Pair<Operation, Pair<Double,Double>>(Operation.BUY, new Pair<>(150.90, 7.00)));
		operations.put(new Pair<Integer, String>(4, "simo96"), new Pair<Operation, Pair<Double,Double>>(Operation.RENT, new Pair<>(80.00, 15.50)));
		operations.put(new Pair<Integer, String>(5, "simo96"), new Pair<Operation, Pair<Double,Double>>(Operation.SKIPASS, new Pair<>(160.90, 4.00)));
		operations.put(new Pair<Integer, String>(6, "anto63"), new Pair<Operation, Pair<Double,Double>>(Operation.INSTRUCTOR, new Pair<>(70.00, 4.00)));
		operations.put(new Pair<Integer, String>(7, "meri91"), new Pair<Operation, Pair<Double,Double>> (Operation.INSTRUCTOR, new Pair<>(65.00, 1.00)));
		return operations;
	}

}
