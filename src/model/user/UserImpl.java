package model.user;


import model.admin.enums.Instructor;
import model.admin.enums.Object1;
import model.admin.enums.Object2;
import model.admin.enums.Operation;
import model.admin.enums.Season;
import model.admin.enums.Skipass;
import model.user.interfaces.User;

public class UserImpl implements User {
	
	String username;
	String password;
	String name;
	String surname;
	
	ShoppingCartImpl userCart;
	
	UserImpl(String username, String password, String name, String surname){
		this.username = username;
		this.password = password;
		this.name = name;
		this.surname = surname;
		this.userCart = new ShoppingCartImpl(this.username);
	}

	@Override
	public void buyProduct(int quantity, Object1 obj) {
		userCart.cart.put(new Pair<>(userCart.count, this.username, 
				new Pair<>(Operation.BUY, new Pair<>(obj.getObjectBuyPrice(quantity), )));		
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
