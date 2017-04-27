package model.user.interfaces;

import java.util.Map;

import model.admin.enums.Operation;
import model.user.Pair;

public interface User {
	
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(String username, String password, 
			String name, String surname);
	
}
