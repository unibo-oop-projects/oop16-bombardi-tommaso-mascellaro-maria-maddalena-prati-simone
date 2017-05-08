package model.user.interfaces;

import java.util.Map;
import java.util.Optional;

import model.admin.Pair;
import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;

public interface User {
	
	//USER
	public Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> checkout(int savedOps);
	
	//USER LOGIN
	public void register(String username, String password, String name, String surname) throws IllegalStateException;
    public void checkLogin(String username, String password) throws UnsupportedOperationException;
    public Optional<String> getLoggedUserName();
    public void logout();
    
    //MEMORIZZAZIONE UTENTI
    public void addUsers(Map<Pair<String, String>, Pair<String, String>> users);
    public Map<Pair<String, String>, Pair<String, String>> getUsers();
	
	//SHOPPING CART
	public void buyProduct(int quantity, Object1 obj);
    public void rentProduct(int quantity, Object2 obj, int duration, Season season);
    public void depositProduct(int numObj, int duration, Object2 obj);
    public void bookLesson(int numStudents, Season season, Instructor instructor);
    public void buySkiPass(int quantity, Skipass skipass, Season season);	
	public void removeFromCart(int index) throws IllegalArgumentException;
	public void emptyCart();
	public Map<Integer, Pair<String, Pair<String, String>>> getCartDetails();
	public String getCartTotalPrice();
	
	//PAYMENT
	public boolean checkPayment(String owner, String code, String date, int cvc) throws IllegalArgumentException;
}
