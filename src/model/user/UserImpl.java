package model.user;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;

import controller.ControllerImpl;
import controller.interfaces.Controller;
import model.admin.AdminImpl;
import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.user.interfaces.ShoppingCart;
import model.user.interfaces.User;
import model.user.interfaces.UserLogin;

public class UserImpl implements User, ShoppingCart, UserLogin{
	
	private final AdminImpl ai;  //TOMMASO METTE A POSTO TUTTO
	
	//CARRELLO
	private Map<Integer, Pair<Operation, Pair<Double, Double>>> cart = new HashMap<>();
	private Map<Integer, Pair<Double, Pair<String, String>>> cartDetails = new HashMap<>();
	private int count = 1; 
	
	//UTENTE
	private Map<Pair<String, String>, Pair<String, String>> users;
	private Optional<String> currentUser = Optional.empty();
	
	public UserImpl(){
		this.ai = new AdminImpl();
		this.users = new HashMap<>(this.ai.demoUsers());
	}
	
	//USER LOGIN
		@Override
		public void register(String username, String password, String name, String surname) {
			for (Pair<String, String> p : users.keySet()) {
				if (username.equals(p.getX())) {
					//USERNAME ALREADY EXIST
					throw new UnsupportedOperationException();
				}
			}
			this.updateUsers();
			//CREATE NEW USER
			users.put(new Pair<>(username, password), new Pair<>(name, surname));
		}
		public Map<Pair<String, String>, Pair<String, String>> getUsers() {
			this.updateUsers();
			return users;
		}
		@Override
		public boolean checkLogin(String username, String password) {
			for (Pair<String, String> p : users.keySet()) {
				if (username.equals(p.getX()) && password.equals(p.getY())) {
						//LOGIN OK
						return true;
					} 
			}
			return false;
		}
		private void updateUsers() {
			Controller ci=new ControllerImpl();	
			HashSet<Pair<String, String>> us = new HashSet<>();
			try {
				us.addAll(ci.readUsers().keySet());
			} catch(UnsupportedOperationException exc) {}
			for(Pair<String, String> elem : us) {
				if(!this.users.keySet().contains(elem)) this.users.put(elem, ci.readUsers().get(elem));
			}
		}
	
	//USER
	@Override
	public void checkout() {
		Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> completedOps = new HashMap<>();
		int l = ai.getAllOperations().size();
		for (int i : this.cart.keySet()) {
			completedOps.put(new Pair<>(i+l, this.currentUser.get()), this.cart.get(i));
		}
		ai.addOperations(completedOps);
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
			System.out.println(i + cartDetails.get(i).getY().getX() + " ----> Price = " + cartDetails.get(i).getX());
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
}
