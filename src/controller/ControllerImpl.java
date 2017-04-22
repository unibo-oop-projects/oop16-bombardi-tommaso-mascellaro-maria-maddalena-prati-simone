package controller;

import java.io.File;
import java.util.Map;
import java.util.Set;

import controller.interfaces.Controller;
import model.admin.AdminImpl;
import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.admin.interfaces.Admin;

public class ControllerImpl extends UtilitiesImpl implements Controller {
	
	private final Admin ma;
	private final Demo demo;
    private final String dir;
    private final File directory;
    private final File fileOperations;
    
	public ControllerImpl() {
		this.ma=new AdminImpl();
		this.demo=new Demo();
		this.dir=System.getProperty("user.home")+System.getProperty("file.separator")+"SkiCenter DB";
		this.directory=new File(dir);
		this.fileOperations=new File(this.dir+System.getProperty("file.separator")+"fileOperations.dat");
		this.startApplication();
		this.demo.setDemo(this.ma.getAdmins(), this.ma.getOperations());
		this.saveOperations();	
	}
	
	@SuppressWarnings("unchecked")
	private void startApplication() {
		//CREAZIONE CARTELLA
		try {
			this.createDir(this.directory);
		} catch (IllegalArgumentException exc) {
			System.out.println("SkiCenter DB Directory Non Creata Correttamente");
		}
		//CREAZIONE FILE OPERAZIONI
		try {
			this.createFile(this.fileOperations);
		} catch (IllegalArgumentException exc) {
			System.out.println("Operations File Non Creato Correttamente");
		}
		//INIZIALIZZAZIONE MAPPA OPERAZIONI
		try {
			if(this.readFile(this.fileOperations).isPresent()) {
				this.ma.addStartOperations((Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>>)this.readFile(this.fileOperations).get());
			}
		} catch (IllegalArgumentException exc) {}
	}
	private void saveOperations() {
		try {
			this.writeFile(ma.getOperations(), this.fileOperations);
		} catch (IllegalArgumentException exc) {
			System.out.println("Errore Durante La Scrittura Su File");
		}
	}	
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) {
		if(this.checkUsers(username).isPresent()&&this.checkUsers(password).isPresent()) ma.loginAdmin(username, password);
		else throw new IllegalArgumentException();
	}
	public void loginUser (String username, String password) {
		if(this.checkUsers(username).isPresent()&&this.checkUsers(password).isPresent()) ;
		else throw new IllegalArgumentException();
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
	public Set<Season> getSeasons() {
		return ma.getSeasons();
	}
	public Set<Operation> getOperationTypes() {
		return ma.getOperationTypes();
	}
	public Object1 getBuyObject(String image) {
		return ma.getBuyObject(image);
	}
	public Object2 getRentAndStorageObject(String image) {
		return ma.getRentAndStorageObject(image);
	}
	public Instructor getInstructor(String description) {
		return ma.getInstructor(description);
	}
	public Skipass getSkipass(String description) {
		return ma.getSkipass(description);
	}
	public Season getSeason(String detail) {
		return ma.getSeason(detail);
	}
	public Operation getOperationType(String description) {
		return ma.getOperationType(description);
	}
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addBuyObject (Object1 obj, String numObj) {
		if(!this.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addRentObject (Object2 obj, String numObj, String numDays, Season season) {
		if(!this.checkObjects(numObj).isPresent()||!this.checkDays(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addInstructor (Instructor type, String numStudents, Season season) {
		if(!this.checkStudents(numStudents).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addSkipass (Skipass type, String numObj, Season season) {
		if(!this.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addStorage (Object2 obj, String numObj, String numDays) {
		if(!this.checkObjects(numObj).isPresent()||!this.checkDays(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	
	//MEMORIZZAZIONE OPERAZIONI
	public void completeOperations(Map<Integer, Pair<Operation, Pair<Double, Double>>> op, String username) {
		this.ma.addOperations(op, username);
		this.saveOperations();
	}
	
	//CALCOLO PREZZO OPERAZIONE
	public String getBuyPrice(Object1 obj, String numObj) {
		if(!this.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else return ma.round(ma.getBuyPrice(obj, this.checkObjects(numObj).get()))+" €";
	}
	public String getRentPrice(Object2 obj, String numObj, String numDays, Season season) {
		if(!this.checkObjects(numObj).isPresent()||!this.checkDays(numDays).isPresent()) throw new IllegalArgumentException();	
		else return ma.round(ma.getRentPrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get(), season))+" €";
	}
	public String getInstructorPrice(Instructor inst, String numSkiers, Season season) {
		if(!this.checkStudents(numSkiers).isPresent()) throw new IllegalArgumentException();
		else return ma.round(ma.getInstructorPrice(inst, this.checkStudents(numSkiers).get(), season))+" €";
	}
	public String getSkipassPrice(Skipass skip, String numObj, Season season) {
		if(!this.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else return ma.round(ma.getSkipassPrice(skip, this.checkObjects(numObj).get(), season))+" €";
	}
	public String getStoragePrice(Object2 obj, String numObj, String numDays) {
		if(!this.checkObjects(numObj).isPresent()||!this.checkDays(numDays).isPresent()) throw new IllegalArgumentException();
		return ma.round(ma.getStoragePrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get()))+" €";
	}
	
	//SALDO NEGOZIO E GESTIONE OPERAZIONI
	public Set<Pair<Integer, String>> getAllOperations() {
		return ma.getAllOperations();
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
	public String getOperationDescription(Pair<Integer, String> operation) {
		return ma.getOperationDescription(operation);
	}
	public String getOperationDetail(Pair<Integer, String> operation) {
		return ma.getOperationDetail(operation);
	}
	public Pair<String, String> getOperationGain(Pair<Integer, String> operation) {
		return ma.getOperationRoundedGain(operation);
	}
	public Pair<String, String> getTotalGain() {
		return ma.getTotalRoundedGain();
	}

}
