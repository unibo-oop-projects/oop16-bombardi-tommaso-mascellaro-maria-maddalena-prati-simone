package controller.interfaces;

import java.util.Map;
import java.util.Set;

import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

public interface Controller {
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) throws IllegalArgumentException;
	public void loginUser (String username, String password) throws IllegalArgumentException;
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects();
	public Set<Object2> getRentAndStorageObjects();
	public Set<Instructor> getInstructors();
	public Set<Skipass> getSkipass();
	public Set<Season> getSeasons();
	public Set<Operation> getOperationTypes();
	public Object1 getBuyObject(String image);
	public Object2 getRentAndStorageObject(String image);
	public Instructor getInstructor(String description);
	public Skipass getSkipass(String description);
	public Season getSeason(String detail);
	public Operation getOperationType(String description);
	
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
	
	//MEMORIZZAZIONE OPERAZIONI
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> readOperations() throws UnsupportedOperationException;
	public void saveOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> op);
	public void completeOperations(Map<Integer, Pair<Operation, Pair<Double, Double>>> op, String username) throws IllegalArgumentException;
	
	//GESTIONE OPERAZIONI E SALDO NEGOZIO
	public Set<Pair<Integer, String>> getAllOperations();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(Operation type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
	public String getOperationDescription(Pair<Integer, String> operation);
	public String getOperationDetail(Pair<Integer, String> operation);
	public Pair<String, String> getOperationGain(Pair<Integer, String> operation);
	public Pair<String, String> getTotalGain();

}
