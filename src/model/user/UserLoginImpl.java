package model.user;

import java.util.HashMap;
import java.util.Map;

import model.user.interfaces.UserLogin;

public class UserLoginImpl implements UserLogin {
	
	private Map<Pair<String, String>, UserImpl> users = new HashMap<>();

	@Override
	public void register(String username, String password, String name, String surname) {
		for (Pair<String, String> p : users.keySet()) {
			if (username.equals(p.getX())) {
				//USERNAME ALREADY EXIST
				throw new IllegalArgumentException();
			}
		}
		//CREATE NEW USER
		users.put(new Pair<>(username, password), new UserImpl(username, password, name, surname));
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

}
