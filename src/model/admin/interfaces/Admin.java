package model.admin.interfaces;

import java.util.List;
import java.util.Map;
import java.util.Set;

import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

public interface Admin {
	
	//AUTENTICAZIONE PROPRIETARI
	public List<Pair<String, String>> getAdmins();
	public void loginAdmin (String username, String password) throws UnsupportedOperationException;
	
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
	
	//CALCOLO PREZZO
	public double getBuyPrice(Object1 obj, int numObj);
	public double getRentPrice(Object2 obj, int numObj, int numDays, Season season);
	public double getInstructorPrice(Instructor inst, int numSkiers, Season season);
	public double getSkipassPrice(Skipass skip, int numObj, Season season);
	public double getStoragePrice(Object2 obj, int numObj, int numDays);
	
	//MEMORIZZAZIONE OPERAZIONI
	public void addStartOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations);
	public void addOperations(Map<Integer, Pair<Operation, Pair<Double, Double>>> operations, String username);
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations();
	
	//GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getAllOperations();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(Operation type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
	public String getOperationDescription(Pair<Integer, String> operation);
	public String getOperationDetail(Pair<Integer, String> operation);
	
	//CALCOLO INCASSI E GUADAGNI
	public String round (double num);
	public Pair<String, String> getTotalRoundedGain();
	public Pair<String, String> getOperationRoundedGain(Pair<Integer, String> operation);
	
}
