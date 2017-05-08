package model.admin.interfaces;

import java.util.Map;
import java.util.Optional;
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
	public void loginAdmin (String username, String password) throws UnsupportedOperationException;
	public void logoutAdmin();
	public Optional<String> getCurrentAdmin();
	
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
	public void addOperations(Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> operations);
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
