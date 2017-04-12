package controller;

import java.util.Set;

import controller.interfaces.Controller;
import model.admin.Instructor;
import model.admin.AdminImpl;
import model.admin.Object1;
import model.admin.Object2;
import model.admin.Operation;
import model.admin.Pair;
import model.admin.Season;
import model.admin.Skipass;

public class ControllerImpl implements Controller {
	
	private final AdminImpl ma;
	
	public ControllerImpl() {
		this.ma=new AdminImpl();
	}
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) {
		if(checkAdmin(username, password)) ma.loginAdmin(username, password);
		else throw new IllegalArgumentException();
	}
	public void loginUser (String username, String password) {
		if(checkUser(username, password)) ;
		else throw new IllegalArgumentException();
	}
	
	//CONTROLLO VALORI INPUT
	private boolean checkAdmin (String username, String password) {
		return ma.checkAdmin(username, password);
	}
	private boolean checkUser (String username, String password) {
		return true;
	}
	private boolean checkQuantity (int numObj) {
		return true;
	}	
	private boolean checkDays (int numDays) {
		return true;
	}
	private boolean checkStudents (int numStudents) {
		return true;
	}
	
	//VISUALIZZAZIONE ARTICOLI DISPONIBILI
	public Set<Object1> getBuyObjects() {	
		return ma.getBuyObjects();
	}
	public Set<Object2> getRentAndStorageObjects() {
		return ma.getRentAndStorageObjects();
	}
	public Set<Instructor> getInstructors() {
		return ma.getInstructors();
	}
	public Set<Skipass> getSkipass() {
		return ma.getSkipass();
	}
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addBuyObject (Object1 obj, int numObj) {
		if(this.checkQuantity(numObj)) {	
		}
		else throw new IllegalArgumentException();
	}
	public void addRentObject (Object2 obj, int numObj, int numDays, Season season) {
		if(this.checkQuantity(numObj) && this.checkDays(numDays)) {
		}
		else throw new IllegalArgumentException();
	}
	public void addInstructor (Instructor type, int numStudents, Season season) {
		if(this.checkStudents(numStudents)) {
		}
		else throw new IllegalArgumentException();
	}
	public void addSkipass (Skipass type, int numObj, Season season) {
		if(this.checkQuantity(numObj)) {		
		}
		else throw new IllegalArgumentException();
	}
	public void addStorage (Object2 obj, int numObj, int numDays) {
		if(this.checkQuantity(numObj) && this.checkDays(numDays)) {
		}
		else throw new IllegalArgumentException();
	}
	
	//SALDO NEGOZIO E GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getAllOperations() {
		return ma.getOperationsKeys();
	}
	public Set<Pair<Integer, String>> getUserOperations(String user) {
		return ma.getUserOperations(user);
	}
	public Set<Pair<Integer, String>> getTypeOperations(Operation type) {
		return ma.getTypeOperations(type);
	}
	public Set<Pair<Integer, String>> getUserAndTypeOperations(String user, Operation type) {
		return ma.getUserAndTypeOperations(user, type);
	}	
	public Pair<Operation, Pair<Double, Double>> getOperation(Pair<Integer, String> operation) {
		return ma.getOperation(operation);
	}
	public String getOperationDetails(Pair<Operation, Pair<Double, Double>> operation) {
		return ma.getOperationDetails(operation);
	}
	public Pair<String, String> getTotalGain() {
		return ma.getTotalRoundedGain();
	}
	public Pair<String, String> getOperationGain(Pair<Operation, Pair<Double, Double>> operation) {
		return ma.getOperationRoundedGain(operation);
	}
	
    private void stampa(ControllerImpl ci, Pair<Integer, String> oper) {
    	System.out.print(oper.getX()+" // ");
    	System.out.print(oper.getY()+" // ");
    	System.out.print(ci.getOperation(oper).getX().getOperationDescription()+" // ");
    	System.out.print(ci.getOperationDetails(ci.getOperation(oper))+" // "); 
    	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getX()+" // ");
    	System.out.print(ci.getOperationGain(ci.getOperation(oper)).getY());       	
    	System.out.println();
    }
	
    public static void main(final String[] args) {   	
        
    	ControllerImpl ci = new ControllerImpl();
        
        ci.loginAdmin("MarioRossi78", "Mros7");
        
        System.out.println("ACQUISTO");
        for(Object1 obj : ci.getBuyObjects()) {
        	System.out.println(obj.getObjectDescription()+" --->> "+obj.getObjectBuyPrice(1));
        }
        System.out.println("NOLEGGIO E DEPOSITO");
        for(Object2 obj : ci.getRentAndStorageObjects()) {
        	System.out.println(obj.getObjectDescription()+" --->> "+obj.getObjectRentPrice(1, 1, Season.MID_SEASON)+" --->> "+obj.getObjectStoragePrice(1, 1));
        }
        System.out.println("MAESTRO");
        for(Instructor inst : ci.getInstructors()) {
        	System.out.println(inst.getInstructorDescription()+" --->> "+inst.getInstructorPrice(1, Season.MID_SEASON)+" --->> "+inst.getDuration());
        }
        System.out.println("SKIPASS");
        for(Skipass skip : ci.getSkipass()) {
        	System.out.println(skip.getSkipassDescription()+" --->> "+skip.getSkipassPrice(1, Season.MID_SEASON)+" ---> "+skip.getDuration());
        }
        
        System.out.println("TUTTE LE OPERAZIONI");
        for(Pair<Integer, String> oper : ci.getAllOperations()) {
        	ci.stampa(ci, oper);
        }
        System.out.println("OPERAZIONI DELLO USER CICCIO");
        for(Pair<Integer, String> oper : ci.getUserOperations("ciccio")) {
        	ci.stampa(ci, oper);
        }
        System.out.println("OPERAZIONI DI TIPO ACQUISTO");
        for(Pair<Integer, String> oper : ci.getTypeOperations(Operation.BUY)) {
        	ci.stampa(ci, oper);
        }
        System.out.println("OPERAZIONI DELLO USER CICCIO DI TIPO SKIPASS");
        for(Pair<Integer, String> oper : ci.getUserAndTypeOperations("ciccio", Operation.SKIPASS)) {
        	ci.stampa(ci, oper);
        }
        
        System.out.println("INCASSO TOTALE= "+ci.getTotalGain().getX());
        System.out.println("GUADAGNO TOTALE= "+ci.getTotalGain().getY());
       
    }

}
