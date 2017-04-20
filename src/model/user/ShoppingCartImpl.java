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
	
	Map<Pair<Integer, String>, Pair<Operation, Pair<Double, Double>>> cart;
	String user;
	int count; 
	
	ShoppingCartImpl(String username) {
		this.user = username;
		this.cart = new HashMap<>();
		this.count = 0;
	}


	@Override
	public void removeFromCart() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void buyProduct(int quantity, Object1 obj) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void noloProduct(int quantity, Object2 obj, int duration, Season season) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void depositProduct(int duration, Object2 obj, Season season) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void bookLesson(int numPeople, int duration, Season season, Instructor type) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void buySkiPass(int quantity, Skipass type, Season season) {
		// TODO Auto-generated method stub
		
	}

}
