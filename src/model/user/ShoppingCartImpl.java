package model.user;

import java.util.HashMap;
import java.util.Map;

import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.user.interfaces.ShoppingCart;

public class ShoppingCartImpl implements ShoppingCart {
	
	Map<Integer, Pair<Operation, Pair<Double, Double>>> cart;
	int count; 
	
	ShoppingCartImpl() {
		this.cart = new HashMap<>();
		this.count = 0;
	}
	@Override
	public void buyProduct(int quantity, Object1 obj) {
		cart.put(this.count, new Pair<>(Operation.BUY, 
				new Pair<>(obj.getObjectBuyPrice(quantity), 5.00)));
		this.count++;
	}
	@Override
	public void noloProduct(int quantity, Object2 obj, int duration, Season season) {
		cart.put(this.count, new Pair<>(Operation.RENT, 
				new Pair<>(obj.getObjectRentPrice(quantity, duration, season), 5.00)));
		this.count++;
	}
	@Override
	public void depositProduct(int numObj, int duration, Object2 obj, Season season) {
		cart.put(this.count, new Pair<>(Operation.STORAGE, 
				new Pair<>(obj.getObjectStoragePrice(numObj, duration), 5.00)));
		this.count++;
	}
	@Override
	public void bookLesson(int numeStudents, Season season, Instructor instructor) {
		cart.put(this.count, new Pair<>(Operation.INSTRUCTOR, 
				new Pair<>(instructor.getInstructorPrice(numeStudents, season), 5.00)));
		this.count++;
	}
	@Override
	public void buySkiPass(int quantity, Skipass skipass, Season season) {
		cart.put(this.count, new Pair<>(Operation.SKIPASS, 
				new Pair<>(skipass.getSkipassPrice(quantity, season), 5.00)));
		this.count++;
	}
	@Override
	public void removeFromCart(int index) {
		cart.remove(index);
		this.count--;
	}
	@Override
	public void checkout() {
	
	}
}
