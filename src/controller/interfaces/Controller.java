package controller.interfaces;

import java.util.Set;

import model.admin.Instructor;
import model.admin.Object1;
import model.admin.Object2;
import model.admin.Operation;
import model.admin.Pair;
import model.admin.Season;
import model.admin.Skipass;

public interface Controller {
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) throws IllegalArgumentException;
	public void loginUser (String username, String password) throws IllegalArgumentException;
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects();
	public Set<Object2> getRentAndStorageObjects();
	public Set<Instructor> getInstructors();
	public Set<Skipass> getSkipass();
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addBuyObject (Object1 obj, int numObj) throws IllegalArgumentException;
	public void addRentObject (Object2 obj, int numObj, int numDays, Season season) throws IllegalArgumentException;
	public void addInstructor (Instructor type, int numStudents, Season season) throws IllegalArgumentException;
	public void addSkipass (Skipass type, int numObj, Season season) throws IllegalArgumentException;
	public void addStorage (Object2 obj, int numObj, int numDays) throws IllegalArgumentException;	

	//SALDO NEGOZIO E GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getAllOperations();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(Operation type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
	public Pair<Operation, Pair<Double, Double>> getOperation(Pair<Integer, String> operation);
	public String getOperationDetails(Pair<Operation, Pair<Double, Double>> pair);
	public Pair<String, String> getTotalGain();
	public Pair<String, String> getOperationGain(Pair<Operation, Pair<Double, Double>> operation);

}
