package model.admin.interfaces;

import java.util.List;
import java.util.Set;

import model.admin.OperationType;
import model.admin.Pair;

public interface ModelAdmin {
	
	//AUTENTICAZIONE PROPRIETARI
	public boolean controlUsernameAndPassword(String username, String password);
	public List<Pair<String, String>> getAdmins();
	
	//GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getOperationsKeys();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(OperationType type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, OperationType type);
	public Pair<OperationType, Pair<Double, Double>> getOperation(Pair<Integer, String> operation);
	public String getOperationDetails(Pair<OperationType, Pair<Double, Double>> operation);
	
	//CALCOLO INCASSI E GUADAGNI
	public Pair<String, String> getTotalRoundedGain();
	public Pair<String, String> getOperationRoundedGain(Pair<OperationType, Pair<Double, Double>> operation);
	
}
