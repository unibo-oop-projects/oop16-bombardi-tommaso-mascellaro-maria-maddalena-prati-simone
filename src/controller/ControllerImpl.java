package controller;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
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
import model.user.UserImpl;
import model.user.interfaces.User;

public class ControllerImpl extends UtilitiesImpl implements Controller {
	
	private final Admin ma;
	private final User mu;
    private final String dir;
    private final File directory;
    private final File fileUsers;
    private final File fileOperations;
    
	public ControllerImpl() {
		this.ma=new AdminImpl();
		this.mu=new UserImpl();
		this.dir=System.getProperty("user.home")+System.getProperty("file.separator")+"SkiCenter DB";
		this.directory=new File(dir);
		this.fileUsers=new File(this.dir+System.getProperty("file.separator")+"fileUsers.dat");
		this.fileOperations=new File(this.dir+System.getProperty("file.separator")+"fileOperations.dat");
		this.createFolderAndFiles();
		this.addFileOperations();
		this.addFileUsers();
	}
	
	//APERTURA APPLICAZIONE
	private void createFolderAndFiles() {
		try {
			this.createDir(this.directory);
		} catch (IllegalStateException exc) {
			System.err.println("SkiCenter DB Directory Non Creata Correttamente");
		}
		try {
			this.createFile(this.fileUsers);
		} catch (IllegalStateException exc) {
			System.err.println("Users File Non Creato Correttamente");
		}
		try {
			this.createFile(this.fileOperations);
		} catch (IllegalStateException exc) {
			System.err.println("Operations File Non Creato Correttamente");
		}
	}
	private void addFileOperations() {
		Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> op;
		try {
			op=new HashMap<>(this.readOperations());
		} catch(UnsupportedOperationException exc) {
			op=new HashMap<>();
		}
		this.ma.addOperations(op);
	}
	private void addFileUsers() {
		Map<Pair<String, String>, Pair<String, String>> us;
		try {
			us=new HashMap<>(this.readUsers());
		} catch(UnsupportedOperationException exc) {
			us=new HashMap<>();
		}
		this.mu.addUsers(us);
	}	
	
	//AUTENTICAZIONE UTENTI E PROPRIETARI
	public void loginAdmin (String username, String password) {
		if(this.checkUsers(username).isPresent()&&this.checkUsers(password).isPresent()) {
			this.ma.loginAdmin(username, password);
		}
		else throw new IllegalArgumentException();
	}
	public void logoutAdmin() {
		this.ma.logoutAdmin();
	}	
	public Optional<String> getCurrentAdmin() {
		return this.ma.getCurrentAdmin();
	}
	public void loginUser (String username, String password) {
		if(this.checkUsers(username).isPresent()&&this.checkUsers(password).isPresent()) {
			this.mu.checkLogin(username, password);
		}
		else throw new IllegalArgumentException();
	}
	public void logoutUser() {
		this.mu.logout();
	}
	public Optional<String> getCurrentUser() {
		return this.mu.getLoggedUserName();
	}
	
	//VISUALIZZAZIONE DI TUTTI I TIPI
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
	
	//RITORNO DEL TIPO SELEZIONATO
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
	
	//CALCOLO PREZZO OPERAZIONE
	public String getBuyPrice(Object1 obj, String numObj) {
		if(this.checkObjects(numObj).isPresent()) {
			return ma.round(ma.getBuyPrice(obj, this.checkObjects(numObj).get()))+" €";
		}
		else throw new IllegalArgumentException();
	}
	public String getRentPrice(Object2 obj, String numObj, String numDays, Season season) {
		if(this.checkObjects(numObj).isPresent()&&this.checkDays(numDays).isPresent()) {
			return ma.round(ma.getRentPrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get(), season))+" €";
		}
		else throw new IllegalArgumentException();
	}
	public String getInstructorPrice(Instructor inst, String numSkiers, Season season) {
		if(this.checkStudents(numSkiers).isPresent()) {
			return ma.round(ma.getInstructorPrice(inst, this.checkStudents(numSkiers).get(), season))+" €";
		}
		else throw new IllegalArgumentException();
	}
	public String getSkipassPrice(Skipass skip, String numObj, Season season) {
		if(this.checkObjects(numObj).isPresent()) {
			return ma.round(ma.getSkipassPrice(skip, this.checkObjects(numObj).get(), season))+" €";
		}
		else throw new IllegalArgumentException();
	}
	public String getStoragePrice(Object2 obj, String numObj, String numDays) {
		if(this.checkObjects(numObj).isPresent()&&this.checkDays(numDays).isPresent()) {
			return ma.round(ma.getStoragePrice(obj, this.checkObjects(numObj).get(), this.checkDays(numDays).get()))+" €";
		}
		else throw new IllegalArgumentException();
	}
	
	//AGGIUNTA ARTICOLI E SERVIZI AL CARRELLO
	public void addBuyObject (Object1 obj, String numObj) {
		if(this.checkObjects(numObj).isPresent()) {
			this.mu.buyProduct(this.checkObjects(numObj).get(), obj);
		}
		else throw new IllegalArgumentException();
	}
	public void addRentObject (Object2 obj, String numObj, String numDays, Season season) {
		if(this.checkObjects(numObj).isPresent()&&this.checkDays(numObj).isPresent()) {
			this.mu.rentProduct(this.checkObjects(numObj).get(), obj, this.checkDays(numDays).get(), season);
		}
		else throw new IllegalArgumentException();
	}
	public void addInstructor (Instructor type, String numStudents, Season season) {
		if(this.checkStudents(numStudents).isPresent()) {
			this.mu.bookLesson(this.checkStudents(numStudents).get(), season, type);
		}
		else throw new IllegalArgumentException();
	}
	public void addSkipass (Skipass type, String numObj, Season season) {
		if(this.checkObjects(numObj).isPresent()) {
			this.mu.buySkiPass(this.checkObjects(numObj).get(), type, season);
		}
		else throw new IllegalArgumentException();
	}
	public void addStorage (Object2 obj, String numObj, String numDays) {
		if(this.checkObjects(numObj).isPresent()&&this.checkDays(numObj).isPresent()) {
			this.mu.depositProduct(this.checkObjects(numObj).get(), this.checkDays(numDays).get(), obj);
		}
		else throw new IllegalArgumentException();
	}
	
	//GESTIONE E VISUALIZZAZIONE DEL CARRELLO
	public Map<Integer, Pair<String, Pair<String, String>>> getCart() {
		Map<Integer, Pair<String, Pair<String, String>>> cart=new HashMap<>();
		for(int num : this.mu.getCartDetails().keySet()) {
			cart.put(num, new Pair<String, Pair<String, String>>
				(this.mu.getCartDetails().get(num).getX()+" €", this.mu.getCartDetails().get(num).getY()));
		}
		
		return this.mu.getCartDetails();
	}
	public String getCartPrice() {
		return this.mu.getCartTotalPrice()+" €";
	}
	public void removeOperation(String index) {
		if(this.checkIndex(index).isPresent()) {
			this.mu.removeFromCart(this.checkIndex(index).get());
		}
		else throw new IllegalArgumentException();
	}
	public void removeAllOperations() {
		this.mu.emptyCart();
	}
	public void pay(String owner, String number, String date, String cvc) {
		if(this.checkName(owner).isPresent()&&this.checkCardNumber(number).isPresent()&&
				this.checkCardDate(date).isPresent()&&this.checkCardCvc(cvc).isPresent()) {
			this.mu.checkPayment(number, date);
		}
		else throw new IllegalArgumentException();
	}
	
	//MEMORIZZAZIONE OPERAZIONI E UTENTI
	@SuppressWarnings("unchecked")
	private Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> readOperations() {
		if(this.readFile(this.fileOperations).isPresent()) {
			return (Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>>)this.readFile(this.fileOperations).get();
		}
		else throw new UnsupportedOperationException();
	}
	public void completeOperations() {
		this.ma.addOperations(this.mu.checkout(this.getAllOperations().size()));
		if(!this.writeFile(this.ma.getOperations(), this.fileOperations).isPresent()) {
			throw new UnsupportedOperationException();
		}
	}
	@SuppressWarnings("unchecked")
	private Map<Pair<String, String>, Pair<String, String>> readUsers() {
		if(this.readFile(this.fileUsers).isPresent()) {
			return (Map<Pair<String, String>, Pair<String, String>>)this.readFile(this.fileUsers).get();
		}
		else throw new UnsupportedOperationException();
	}
	public void registerUser(String username, String password, String name, String surname) {
		if(this.checkName(name).isPresent()&&this.checkName(surname).isPresent()&&
			this.checkUsers(username).isPresent()&&this.checkUsers(password).isPresent()) {
				this.mu.register(username, password, name, surname);
				if(!this.writeFile(this.mu.getUsers(), this.fileUsers).isPresent()) {
					throw new UnsupportedOperationException();
				}
		}
		else throw new IllegalArgumentException();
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
