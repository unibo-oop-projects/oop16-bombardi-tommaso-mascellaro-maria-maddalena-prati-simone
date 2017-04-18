package model.admin.interfaces;

import java.util.List;
import java.util.Set;

import model.admin.Instructor;
import model.admin.Object1;
import model.admin.Object2;
import model.admin.Operation;
import model.admin.Pair;
import model.admin.Season;
import model.admin.Skipass;

public interface Admin {
	
	//AUTENTICAZIONE PROPRIETARI
	public void loginAdmin (String username, String password) throws UnsupportedOperationException;
	public List<Pair<String, String>> getAdmins();
	
	//CONTROLLO VALORI INPUT
	public boolean checkAdmin (String username, String password);
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects();
	public Set<Object2> getRentAndStorageObjects();
	public Set<Instructor> getInstructors();
	public Set<Skipass> getSkipass();
	public Set<Season> getSeasons();
	public Set<Operation> getOperationTypes();
	
	//GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getOperationsKeys();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(Operation type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
	public Pair<Operation, Pair<Double, Double>> getOperation(Pair<Integer, String> operation);
	public String getOperationDetails(Pair<Operation, Pair<Double, Double>> operation);
	
	//CALCOLO PREZZO
	public double getBuyPrice(Object1 obj, int numObj);
	public double getRentPrice(Object2 obj, int numObj, int numDays, Season season);
	public double getInstructorPrice(Instructor inst, int numSkiers, Season season);
	public double getSkipassPrice(Skipass skip, int numObj, Season season);
	public double getStoragePrice(Object2 obj, int numObj, int numDays);
	
	//CALCOLO INCASSI E GUADAGNI
	public Pair<String, String> getTotalRoundedGain();
	public Pair<String, String> getOperationRoundedGain(Pair<Operation, Pair<Double, Double>> operation);
	public String round (double num);
	
}
