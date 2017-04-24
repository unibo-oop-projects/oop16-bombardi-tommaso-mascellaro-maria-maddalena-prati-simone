package model.user;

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
	}

	@Override
	public void checkout() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void payment() {
		// TODO Auto-generated method stub
		
	}

}
