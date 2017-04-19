package controller;

import java.util.Set;

import controller.interfaces.Check;
import controller.interfaces.Controller;
import model.admin.Instructor;
import model.admin.AdminImpl;
import model.admin.Object1;
import model.admin.Object2;
import model.admin.Operation;
import model.admin.Pair;
import model.admin.Season;
import model.admin.Skipass;
import model.admin.interfaces.Admin;

public class ControllerImpl implements Controller {
	
	private final Admin ma;
	private final Check ch;
	
	public ControllerImpl() {
		this.ma=new AdminImpl();
		this.ch=new CheckImpl();
		this.setDemo();
	}
	
	private void setDemo() {
		ma.getAdmins().add(new Pair<String, String>("mario78", "78mario"));
		ma.getAdmins().add(new Pair<String, String>("laura90", "90laura"));
		ma.getAdmins().add(new Pair<String, String>("andrea85", "85andrea"));
		ma.getAdmins().add(new Pair<String, String>("tommi96", "96tommi"));
		ma.getOperations().put(new Pair<Integer, String>(1, "ciccio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.INSTRUCTOR, new Pair<>(50.00, 2.00)));
		ma.getOperations().put(new Pair<Integer, String>(2, "simo"), new Pair<Operation, Pair<Double,Double>>
			(Operation.STORAGE, new Pair<>(32.50, 10.00)));
		ma.getOperations().put(new Pair<Integer, String>(3, "mari"), new Pair<Operation, Pair<Double,Double>>
			(Operation.BUY, new Pair<>(150.90, 7.00)));
		ma.getOperations().put(new Pair<Integer, String>(4, "antonio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.RENT, new Pair<>(80.00, 15.50)));
		ma.getOperations().put(new Pair<Integer, String>(5, "ciccio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.SKIPASS, new Pair<>(160.90, 4.00)));
		ma.getOperations().put(new Pair<Integer, String>(6, "ciccio"), new Pair<Operation, Pair<Double,Double>>
			(Operation.INSTRUCTOR, new Pair<>(70.00, 4.00)));
		ma.getOperations().put(new Pair<Integer, String>(7, "babbo"), new Pair<Operation, Pair<Double,Double>>
			(Operation.INSTRUCTOR, new Pair<>(65.00, 1.00)));
	}
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) {
		if(ch.checkUsers(username).isPresent()&&ch.checkUsers(password).isPresent()) ma.loginAdmin(username, password);
		else throw new IllegalArgumentException();
	}
	public void loginUser (String username, String password) {
		if(ch.checkUsers(username).isPresent()&&ch.checkUsers(password).isPresent()) ;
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
		if(!ch.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addRentObject (Object2 obj, String numObj, String numDays, Season season) {
		if(!ch.checkObjects(numObj).isPresent()||!ch.checkDays(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addInstructor (Instructor type, String numStudents, Season season) {
		if(!ch.checkStudents(numStudents).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addSkipass (Skipass type, String numObj, Season season) {
		if(!ch.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	public void addStorage (Object2 obj, String numObj, String numDays) {
		if(!ch.checkObjects(numObj).isPresent()||!ch.checkDays(numObj).isPresent()) throw new IllegalArgumentException();
		else ;
	}
	
	//CALCOLO PREZZO OPERAZIONE
	public String getBuyPrice(Object1 obj, String numObj) {
		if(!ch.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else return ma.round(ma.getBuyPrice(obj, ch.checkObjects(numObj).get()))+" €";
	}
	public String getRentPrice(Object2 obj, String numObj, String numDays, Season season) {
		if(!ch.checkObjects(numObj).isPresent()||!ch.checkDays(numDays).isPresent()) throw new IllegalArgumentException();	
		else return ma.round(ma.getRentPrice(obj, ch.checkObjects(numObj).get(), ch.checkDays(numDays).get(), season))+" €";
	}
	public String getInstructorPrice(Instructor inst, String numSkiers, Season season) {
		if(!ch.checkStudents(numSkiers).isPresent()) throw new IllegalArgumentException();
		else return ma.round(ma.getInstructorPrice(inst, ch.checkStudents(numSkiers).get(), season))+" €";
	}
	public String getSkipassPrice(Skipass skip, String numObj, Season season) {
		if(!ch.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else return ma.round(ma.getSkipassPrice(skip, ch.checkObjects(numObj).get(), season))+" €";
	}
	public String getStoragePrice(Object2 obj, String numObj, String numDays) {
		if(!ch.checkObjects(numObj).isPresent()||!ch.checkDays(numDays).isPresent()) throw new IllegalArgumentException();
		return ma.round(ma.getStoragePrice(obj, ch.checkObjects(numObj).get(), ch.checkDays(numDays).get()))+" €";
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
	public String getOperationDetails(Pair<Integer, String> operation) {
		return ma.getOperationDetails(operation);
	}
	public Pair<String, String> getOperationGain(Pair<Integer, String> operation) {
		return ma.getOperationRoundedGain(operation);
	}
	public Pair<String, String> getTotalGain() {
		return ma.getTotalRoundedGain();
	}

}
