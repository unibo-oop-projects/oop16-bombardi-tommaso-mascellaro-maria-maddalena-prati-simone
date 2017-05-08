package model.user;

import java.text.NumberFormat;
import java.util.Calendar;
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
	
	//CARRELLO
	private Map<Integer, Pair<Operation, Pair<Double, Double>>> cart = new HashMap<>();
	private Map<Integer, Pair<Double, Pair<String, String>>> cartDetails = new HashMap<>();
	private int count = 1; 
	//UTENTE
	private Map<Pair<String, String>, Pair<String, String>> users;
	private Optional<Pair<String, String>> currentUser = Optional.empty();

	public UserImpl(){
		this.users = new HashMap<>(this.demoUsers());
	}
	
	//LOGIN UTENTE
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
		this.checkLogin(username, password);
	}
	@Override
	public void checkLogin(String username, String password) {
		boolean login=false;
		for (Pair<String, String> p : users.keySet()) {
			if (username.equals(p.getX()) && password.equals(p.getY())) {
					//LOGIN OK
					this.currentUser = Optional.of(new Pair<>(username, password));
					login=true;
				} 
		}
		if(!login) throw new UnsupportedOperationException();
	}
	@Override
	public Optional<String> getLoggedUserName() {
		if(this.currentUser.isPresent()) {
			return Optional.of(this.users.get(this.currentUser.get()).getX() + " " + this.users.get(this.currentUser.get()).getY());
		} 
		return Optional.empty();
	}
	@Override
    public void logout() {
    	this.currentUser = Optional.empty();
    }
	
	//MEMORIZZAZIONE UTENTI
    @Override
	public void addUsers(Map<Pair<String, String>, Pair<String, String>> users) {
		for(Pair<String, String> p : users.keySet()) {
			if(!this.getUsers().containsKey(p)) this.users.put(p, users.get(p));
		}
	}
    @Override
	public Map<Pair<String, String>, Pair<String, String>> getUsers() {
		return users;
	}
	
	//UTENTE
	@Override
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(int savedOps) {
		Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> completedOps = new HashMap<>();
		for (int i : this.cart.keySet()) {
			completedOps.put(new Pair<>(i+savedOps, this.currentUser.get().getX()), this.cart.get(i));
		}
		this.currentUser = Optional.empty();
		this.emptyCart();
		return completedOps;
	}
	
	//CARRELLO
	@Override
	public void buyProduct(int quantity, Object1 obj) {
		cart.put(this.count, new Pair<>(Operation.BUY, 
				new Pair<>(obj.getObjectBuyPrice(quantity), obj.getObjectBuyPrice(1))));
		cartDetails.put(this.count, new Pair<>(obj.getObjectBuyPrice(quantity), 
				new Pair<>("Acquisto " + obj.getObjectDescription(), "Quantit� : " + quantity)));
		this.count++;
	}
	@Override
	public void rentProduct(int quantity, Object2 obj, int duration, Season season) {
		cart.put(this.count, new Pair<>(Operation.RENT, 
				new Pair<>(obj.getObjectRentPrice(quantity, duration, season), obj.getObjectRentPrice(quantity, 1, season))));
		cartDetails.put(this.count, new Pair<>(obj.getObjectRentPrice(quantity, duration, season), 
				new Pair<>("Noleggio " + obj.getObjectDescription(), "Quantit� : " + quantity + "  //  Numero Giorni : " + duration)));
		this.count++;
	}
	@Override
	public void depositProduct(int numObj, int duration, Object2 obj) {
		cart.put(this.count, new Pair<>(Operation.STORAGE, 
				new Pair<>(obj.getObjectStoragePrice(numObj, duration), (double)duration)));
		cartDetails.put(this.count, new Pair<>(obj.getObjectStoragePrice(numObj, duration), 
				new Pair<>("Deposito " + obj.getObjectDescription(), "Quantit� : " + numObj + "  //  Numero Giorni : " + duration)));
		this.count++;
	}
	@Override
	public void bookLesson(int numStudents, Season season, Instructor instructor) {
		cart.put(this.count, new Pair<>(Operation.INSTRUCTOR, 
				new Pair<>(instructor.getInstructorPrice(numStudents, season), instructor.getDuration())));
		cartDetails.put(this.count, new Pair<>(instructor.getInstructorPrice(numStudents, season), 
				new Pair<>("Lezione con " + instructor.getInstructorDescription(), "Numero studenti : " + numStudents)));
		this.count++;
	}
	@Override
	public void buySkiPass(int quantity, Skipass skipass, Season season) {
		cart.put(this.count, new Pair<>(Operation.SKIPASS, 
				new Pair<>(skipass.getSkipassPrice(quantity, season), skipass.getDuration())));
		cartDetails.put(this.count, new Pair<>(skipass.getSkipassPrice(quantity, season), 
				new Pair<>("Acquisto Skipass per " + skipass.getSkipassDescription(), "Quantit� : " + quantity)));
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
	public Map<Integer, Pair<Operation, Pair<Double, Double>>> getCart() {
		return cart;
	}
	@Override
	public Map<Integer, Pair<String, Pair<String, String>>> getCartDetails() {
		Map<Integer, Pair<String, Pair<String, String>>> cd = new HashMap<>();
		for(final int i : this.cartDetails.keySet()) {
			cd.put(i, new Pair<>(this.round(this.cartDetails.get(i).getX())+" �", this.cartDetails.get(i).getY()));
		}
		return cd;
	}
	@Override
	public void emptyCart() {
		this.count = 1;
		this.cart.clear();
		this.cartDetails.clear();
	}
	@Override
	public String getCartTotalPrice() {
		double totalPrice = 0;
		for(final int i : this.cartDetails.keySet()) {
			totalPrice = totalPrice + this.cartDetails.get(i).getX();
		}
		return this.round(totalPrice)+" �";
	}
	
	//PAGAMENTO
	@Override
	public boolean checkPayment(String owner, String code, String date, int cvc) {
		if(this.checkDate(date) && this.checkCardCode(code)) {
			return true;
		} else {
			throw new IllegalArgumentException();
		}
	}
	//CHECK PER IL PAGAMENTO
	private boolean checkCardCode(String code){
		long numCard = 0L;
		if(!code.isEmpty() && code.length() == 16) {
			try {
	            numCard = Long.parseLong(code);
	        } catch (NumberFormatException e) {}
			if(numCard == 0L) {
				return false;   
			} else{
				return true;
			}
		}
		return false;
	}
	private boolean checkDate(String date){
		final String expireMonth = date.substring(0, 2);
		final String expireYear = date.substring(3, 7);
		int month = 0;
		int year = 0;
		Calendar today = Calendar.getInstance();
		
		if(date.substring(2, 3).equals("/")) {
			try {
				month = Integer.parseInt(expireMonth);
		        year = Integer.parseInt(expireYear);
			} catch (NumberFormatException e) {}
			if(month == 0 || year == 0) {
				return false;  
			} 
			if ((month <= 12) && (month > 0)) {
				if (year > today.get(Calendar.YEAR)) {
					return true;
				} else if (year == today.get(Calendar.YEAR)) {
					if (month >= today.get(Calendar.MONTH)) {
						return true;
					}
				}
			}
		}
		return false;
	}

//ARROTONDAMENTO PREZZI
	private String round (double num) {
		NumberFormat numForm = NumberFormat.getInstance();
		numForm.setMaximumFractionDigits(2);
		numForm.setMinimumFractionDigits(2);
		return numForm.format(num);
	}
}