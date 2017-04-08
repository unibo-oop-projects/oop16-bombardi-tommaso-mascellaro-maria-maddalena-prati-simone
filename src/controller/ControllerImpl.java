package controller;

import java.util.Set;

import controller.interfaces.Controller;
import model.admin.ModelAdminImpl;
import model.admin.OperationType;
import model.admin.Pair;

public class ControllerImpl implements Controller {
	
	private final ModelAdminImpl mpi;
	
	public ControllerImpl() {
		this.mpi=new ModelAdminImpl();
	}
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) {
		if(checkAdmin(username, password)) {
			System.out.println("Login effettuato correttamente");
		}
		else throw new IllegalArgumentException();
	}
	public void loginUser (String username, String password) {
		if(checkUser(username, password)) {
		}
		else throw new IllegalArgumentException();
	}
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addObjectToBuy (String objCode, int quantity, int size) {
		if(this.checkQuantity(quantity)) {		
		}
		else throw new IllegalArgumentException();
	}
	public void addObjectToRent (String objCode, int quantity, int size, int days, int season) {
		if(this.checkQuantity(quantity) && this.checkDays(days)) {		
		}
		else throw new IllegalArgumentException();
	}
	public void addInstructor (boolean ski, int skiers, int hours, int season) {
	}
	public void addSkipass (double days, int season) {
	}
	public void addStorage (String objCode, int quantity, double days) {
		if(this.checkQuantity(quantity) && this.checkDays(days)) {	
		}
		else throw new IllegalArgumentException();
	}
	
	//CONTROLLO VALORI DEGLI INPUT
	private boolean checkAdmin (String username, String password) {
		return mpi.controlUsernameAndPassword(username, password);
	}
	private boolean checkUser (String username, String password) {
		return true;
	}
	private boolean checkQuantity (int quantity) {
		return true;
	}	
	private boolean checkDays (double days) {
		return true;
	}
	
	//SALDO NEGOZIO E GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getAllOperations() {
		return mpi.getOperationsKeys();
	}
	public Set<Pair<Integer, String>> getUserOperations(String user) {
		return mpi.getUserOperations(user);
	}
	public Set<Pair<Integer, String>> getTypeOperations(OperationType type) {
		return mpi.getTypeOperations(type);
	}
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, OperationType type) {
		return mpi.getUserAndTypeOperations(user, type);
	}	
	public Pair<OperationType, Pair<Double, Double>> getOperation(Pair<Integer, String> operation) {
		return mpi.getOperation(operation);
	}
	public String getOperationDetails(Pair<OperationType, Pair<Double, Double>> operation) {
		return mpi.getOperationDetails(operation);
	}
	public Pair<String, String> getTotalGain() {
		return mpi.getTotalRoundedGain();
	}
	public Pair<String, String> getOperationGain(Pair<OperationType, Pair<Double, Double>> operation) {
		return mpi.getOperationRoundedGain(operation);
	}
	
    public static void main(final String[] args) {
        ControllerImpl ci = new ControllerImpl();
        ci.loginAdmin("MarioRossi78", "Mros7");
        System.out.println("TUTTE LE OPERAZIONI");
        for(Pair<Integer, String> oper : ci.getAllOperations()) {
        	System.out.print(oper.getX()+" // ");
        	System.out.print(oper.getY()+" // ");
        	System.out.print(ci.getOperation(oper).getX().getOperationDescription()+" // ");
        	System.out.print(ci.getOperationDetails(ci.getOperation(oper))+" // "); 
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getX()+" // ");
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getY());       	
        	System.out.println();
        }
        System.out.println("OPERAZIONI DELLO USER CICCIO");
        for(Pair<Integer, String> oper : ci.getUserOperations("ciccio")) {
        	System.out.print(oper.getX()+" // ");
        	System.out.print(oper.getY()+" // ");
        	System.out.print(ci.getOperation(oper).getX().getOperationDescription()+" // ");
        	System.out.print(ci.getOperationDetails(ci.getOperation(oper))+" // "); 
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getX()+" // ");
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getY());       	
        	System.out.println();
        }
        System.out.println("OPERAZIONI DI TIPO ACQUISTO");
        for(Pair<Integer, String> oper : ci.getTypeOperations(OperationType.BUY)) {
        	System.out.print(oper.getX()+" // ");
        	System.out.print(oper.getY()+" // ");
        	System.out.print(ci.getOperation(oper).getX().getOperationDescription()+" // ");
        	System.out.print(ci.getOperationDetails(ci.getOperation(oper))+" // "); 
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getX()+" // ");
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getY());       	
        	System.out.println();
        }
        System.out.println("OPERAZIONI DELLO USER CICCIO DI TIPO SKIPASS");
        for(Pair<Integer, String> oper : ci.getUserAndTypeOperations("ciccio", OperationType.SKIPASS)) {
        	System.out.print(oper.getX()+" // ");
        	System.out.print(oper.getY()+" // ");
        	System.out.print(ci.getOperation(oper).getX().getOperationDescription()+" // ");
        	System.out.print(ci.getOperationDetails(ci.getOperation(oper))+" // "); 
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getX()+" // ");
        	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getY());       	
        	System.out.println();
        }
        System.out.println("INCASSO TOTALE= "+ci.getTotalGain().getX());
        System.out.println("GUADAGNO TOTALE= "+ci.getTotalGain().getY());

       
    }

}
