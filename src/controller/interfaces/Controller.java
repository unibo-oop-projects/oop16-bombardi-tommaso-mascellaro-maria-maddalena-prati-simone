package controller.interfaces;

import java.util.Optional;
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
	
	//CONTROLLO VALORI INPUT
	public Optional<Integer> checkObjects (String num);
	public Optional<Integer> checkDays (String num);
	public Optional<Integer> checkStudents (String num);
	public Optional<String> checkUsers (String info);
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects();
	public Set<Object2> getRentAndStorageObjects();
	public Set<Instructor> getInstructors();
	public Set<Skipass> getSkipass();
	public Set<Season> getSeasons();
	public Set<Operation> getOperationTypes();
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addBuyObject (Object1 obj, String numObj) throws IllegalArgumentException;
	public void addRentObject (Object2 obj, String numObj, String numDays, Season season) throws IllegalArgumentException;
	public void addInstructor (Instructor type, String numStudents, Season season) throws IllegalArgumentException;
	public void addSkipass (Skipass type, String numObj, Season season) throws IllegalArgumentException;
	public void addStorage (Object2 obj, String numObj, String numDays) throws IllegalArgumentException;
	
	//CALCOLO PREZZO OPERAZIONE
	public String getBuyPrice(Object1 obj, String numObj) throws IllegalArgumentException;
	public String getRentPrice(Object2 obj, String numObj, String numDays, Season season) throws IllegalArgumentException;
	public String getInstructorPrice(Instructor inst, String numSkiers, Season season) throws IllegalArgumentException;
	public String getSkipassPrice(Skipass skip, String numObj, Season season) throws IllegalArgumentException;
	public String getStoragePrice(Object2 obj, String numObj, String numDays) throws IllegalArgumentException;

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
