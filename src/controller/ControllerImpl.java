package controller;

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

public class ControllerImpl extends CheckImpl implements Controller {
	
	private final Admin ma;
	private final Demo demo;
	
	public ControllerImpl() {
		this.ma=new AdminImpl();
		this.demo=new Demo();

		this.demo.setDemo(this.ma.getAdmins(), this.ma.getOperations());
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
	
	//CALCOLO PREZZO OPERAZIONE
	public Pair<Double, String> getBuyPrice(Object1 obj, String numObj) {
		if(!this.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else {
			double price=ma.getBuyPrice(obj, this.checkObjects(numObj).get());	
			return new Pair<Double, String>(price, ma.round(price)+" €");
		}
	}
	public Pair<Double, String> getRentPrice(Object2 obj, String numObj, String numDays, Season season) {
		if(!this.checkObjects(numObj).isPresent()||!this.checkDays(numDays).isPresent()) throw new IllegalArgumentException();	
		else {
			double price=ma.getRentPrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get(), season);
			return new Pair<Double, String>(price, ma.round(price)+" €");
		}
	}
	public Pair<Double, String> getInstructorPrice(Instructor inst, String numSkiers, Season season) {
		if(!this.checkStudents(numSkiers).isPresent()) throw new IllegalArgumentException();
		else {
			double price=ma.getInstructorPrice(inst, this.checkStudents(numSkiers).get(), season);
			return new Pair<Double, String>(price, ma.round(price)+" €");
		}
	}
	public Pair<Double, String> getSkipassPrice(Skipass skip, String numObj, Season season) {
		if(!this.checkObjects(numObj).isPresent()) throw new IllegalArgumentException();
		else {
			double price=ma.getSkipassPrice(skip, this.checkObjects(numObj).get(), season);
			return new Pair<Double, String>(price, ma.round(price)+" €");
		}
	}
	public Pair<Double, String> getStoragePrice(Object2 obj, String numObj, String numDays) {
		if(!this.checkObjects(numObj).isPresent()||!this.checkDays(numDays).isPresent()) throw new IllegalArgumentException();
		else {
			double price=ma.getStoragePrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get());
			return new Pair<Double, String>(price, ma.round(price)+" €");
		}
	}
	
	//SALDO NEGOZIO E GESTIONE OPERAZIONI
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> getOperations() {
		return ma.getOperations();
	}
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
