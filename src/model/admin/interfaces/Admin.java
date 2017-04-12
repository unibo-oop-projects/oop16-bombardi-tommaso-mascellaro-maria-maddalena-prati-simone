package model.admin.interfaces;

import java.util.List;
import java.util.Set;

import model.admin.Instructor;
import model.admin.Object1;
import model.admin.Object2;
import model.admin.Operation;
import model.admin.Pair;
import model.admin.Skipass;

public interface Admin {
	
	//AUTENTICAZIONE PROPRIETARI
	public void loginAdmin (String username, String password);
	public List<Pair<String, String>> getAdmins();
	
	//CONTROLLO VALORI INPUT
	public boolean checkAdmin (String username, String password);
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects();
	public Set<Object2> getRentAndStorageObjects();
	public Set<Instructor> getInstructors();
	public Set<Skipass> getSkipass();
	
	//GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getOperationsKeys();
	public Set<Pair<Integer, String>> getUserOperations(String user);
	public Set<Pair<Integer, String>> getTypeOperations(Operation type);
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type);
	public Pair<Operation, Pair<Double, Double>> getOperation(Pair<Integer, String> operation);
	public String getOperationDetails(Pair<Operation, Pair<Double, Double>> operation);
	
	//CALCOLO INCASSI E GUADAGNI
	public Pair<String, String> getTotalRoundedGain();
	public Pair<String, String> getOperationRoundedGain(Pair<Operation, Pair<Double, Double>> operation);
	public String round (double num);
	
}
