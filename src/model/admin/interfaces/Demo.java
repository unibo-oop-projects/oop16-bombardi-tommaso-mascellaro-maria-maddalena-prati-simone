package model.admin.interfaces;

import java.util.List;
import java.util.Map;

import model.admin.Pair;
import model.admin.enums.Operation;

public interface Demo {
	
	public List<Pair<String, String>> demoAdmins();
	public Map<Pair<String, String>, Pair<String, String>> demoUsers();
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> demoOperations();

}
