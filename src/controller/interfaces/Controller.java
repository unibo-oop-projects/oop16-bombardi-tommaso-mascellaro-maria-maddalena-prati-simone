package controller.interfaces;

import java.util.Set;

import model.admin.OperationType;
import model.admin.Pair;

public interface Controller {
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) throws IllegalArgumentException;
	public void loginUser (String username, String password) throws IllegalArgumentException;
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addObjectToBuy (String objCode, int quantity, int size) throws IllegalArgumentException;
	public void addObjectToRent (String objCode, int quantity, int size, int days, int season) throws IllegalArgumentException;
	public void addInstructor (boolean ski, int skiers, int hours, int season);
	public void addSkipass (double days, int season);
	public void addStorage (String objCode, int quantity, double days) throws IllegalArgumentException;	

	//SALDO NEGOZIO E GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getAllOperations();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(OperationType type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, OperationType type);
	public Pair<OperationType, Pair<Double, Double>> getOperation(Pair<Integer, String> operation);
	public String getOperationDetails(Pair<OperationType, Pair<Double, Double>> pair);
	public Pair<String, String> getTotalGain();
	public Pair<String, String> getOperationGain(Pair<OperationType, Pair<Double, Double>> operation);

}
