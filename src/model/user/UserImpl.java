package model.user;

import model.user.interfaces.Object1;
import model.user.interfaces.Object2;
import model.user.interfaces.Season;
import model.user.interfaces.User;

public class UserImpl implements User {
	
	String username;
	String password;
	String name;
	String surname;
	
	UserImpl(String username, String password, String name, String surname){
		this.username = username;
		this.password = password;
		this.name = name;
		this.surname = surname;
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
	public void bookLesson(int numPeople, int duration, Season season, boolean instructorType) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void buySkiPass(int quantity, int duration, Season season) {
		// TODO Auto-generated method stub
		
	}

}
