package model.user;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import model.admin.DemoImpl;
import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.user.interfaces.User;

public class UserImpl extends DemoImpl implements User{
	
	//CART
	private Map<Integer, Pair<Operation, Pair<Double, Double>>> cart = new HashMap<>();
	private Map<Integer, Pair<Double, Pair<String, String>>> cartDetails = new HashMap<>();
	private int count = 1; 
	
	//USER
	private Map<Pair<String, String>, Pair<String, String>> users;
	private Optional<String> currentUser = Optional.empty();
	
	public UserImpl(){
		this.users = new HashMap<>(this.demoUsers());
	}
	
	//USER LOGIN
	@Override
	public void register(String username, String password, String name, String surname) {
		for (Pair<String, String> p : users.keySet()) {
			if (username.equals(p.getX())) {
				//USERNAME ALREADY EXIST
				throw new IllegalStateException();
			}
		}
		//CREATE NEW USER
		users.put(new Pair<>(username, password), new Pair<>(name, surname));
	}
	@Override
	public boolean checkLogin(String username, String password) {
		for (Pair<String, String> p : users.keySet()) {
			if (username.equals(p.getX()) && password.equals(p.getY())) {
					//LOGIN OK
					this.currentUser = Optional.of(username);
					return true;
				} 
		}
		return false;
	}
	//MEMORIZZAZIONE UTENTI
	public void addUsers(Map<Pair<String, String>, Pair<String, String>> users) {
		for(Pair<String, String> p : users.keySet()) {
			if(!this.getUsers().containsKey(p)) this.users.put(p, users.get(p));
		}
	}
	public Map<Pair<String, String>, Pair<String, String>> getUsers() {
		return users;
	}
	
	//USER
	@Override
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(int savedOps) {
		Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> completedOps = new HashMap<>();
		for (int i : this.cart.keySet()) {
			completedOps.put(new Pair<>(i+savedOps, this.currentUser.get()), this.cart.get(i));
		}
		this.currentUser = Optional.empty();
		this.emptyCart();
		return completedOps;
	}
	
	//SHOPPING CART
	@Override
	public void buyProduct(int quantity, Object1 obj) {
		cart.put(this.count, new Pair<>(Operation.BUY, 
				new Pair<>(obj.getObjectBuyPrice(quantity), obj.getObjectBuyPrice(1))));
		cartDetails.put(this.count, new Pair<>(obj.getObjectBuyPrice(quantity), 
				new Pair<>(" - Acquisto " + obj.getObjectDescription(), "Quantità : " + quantity)));
		this.count++;
	}
	@Override
	public void rentProduct(int quantity, Object2 obj, int duration, Season season) {
		cart.put(this.count, new Pair<>(Operation.RENT, 
				new Pair<>(obj.getObjectRentPrice(quantity, duration, season), obj.getObjectRentPrice(quantity, 1, season))));
		cartDetails.put(this.count, new Pair<>(obj.getObjectRentPrice(quantity, duration, season), 
				new Pair<>(" - Noleggio " + obj.getObjectDescription() + " per " + duration + " giorno/i" + 
				" - Periodo : " + season.getSeasonDescription(), "Quantità : " + quantity)));
		this.count++;
	}
	@Override
	public void depositProduct(int numObj, int duration, Object2 obj) {
		cart.put(this.count, new Pair<>(Operation.STORAGE, 
				new Pair<>(obj.getObjectStoragePrice(numObj, duration), (double)duration)));
		cartDetails.put(this.count, new Pair<>(obj.getObjectStoragePrice(numObj, duration), 
				new Pair<>(" - Deposito " + obj.getObjectDescription() + " per " + duration + " giorno/i",
				"Quantità : " + numObj)));
		this.count++;
	}
	@Override
	public void bookLesson(int numStudents, Season season, Instructor instructor) {
		cart.put(this.count, new Pair<>(Operation.INSTRUCTOR, 
				new Pair<>(instructor.getInstructorPrice(numStudents, season), instructor.getDuration())));
		cartDetails.put(this.count, new Pair<>(instructor.getInstructorPrice(numStudents, season), 
				new Pair<>(" - Lezione con " + instructor.getInstructorDescription() + 
				" - Periodo : " + season.getSeasonDescription(), "Numero studenti : " + numStudents)));
		this.count++;
	}
	@Override
	public void buySkiPass(int quantity, Skipass skipass, Season season) {
		cart.put(this.count, new Pair<>(Operation.SKIPASS, 
				new Pair<>(skipass.getSkipassPrice(quantity, season), skipass.getDuration())));
		cartDetails.put(this.count, new Pair<>(skipass.getSkipassPrice(quantity, season), 
				new Pair<>(" - Acquisto Skipass per " + skipass.getSkipassDescription() + 
				" - Periodo : " + season.getSeasonDescription(), "Quantità : " + quantity)));
		this.count++;
	}
	@Override
	public void removeFromCart(int index) {
		if (index <= cart.size()) {
			for(int i = index ; i < cart.keySet().size() ; i++) {
				cart.replace(i, cart.get(i), cart.get(i+1));
				cartDetails.replace(i, cartDetails.get(i), cartDetails.get(i+1));
			}
			cart.remove(cart.keySet().size());
			cartDetails.remove(cartDetails.keySet().size());
			this.count--;
		} else {
			throw new IllegalArgumentException();
		}
	}
	@Override
	public void printCartDetails() {
		for (int i : cartDetails.keySet()) {
			System.out.println(i + cartDetails.get(i).getY().getX() + " - Price = " + cartDetails.get(i).getX());
			System.out.println(cartDetails.get(i).getY().getY());
		}
	}
	public Map<Integer, Pair<Operation, Pair<Double, Double>>> getCart() {
		return cart;
	}
	public Map<Integer, Pair<Double, Pair<String, String>>> getCartDetails() {
		return cartDetails;
	}
	@Override
	public void emptyCart() {
		this.cart.clear();
		this.cartDetails.clear();
	}
	//PAYMENT
	@Override
	public boolean checkPayment(String owner, String code, Date date, String cvc) {
		// owner stringa di lettere
		// code numero lungo 16 cifre
		// date che sia nel futuro rispetto a ora e formato corretto
		// cvc che sia un numero di 3 cifre
		return true;
	}
}
