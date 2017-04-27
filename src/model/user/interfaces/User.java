package model.user.interfaces;

import java.util.Map;

import model.admin.Pair;
import model.admin.enums.Operation;

public interface User {
	
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(int savedOps);
	
}
