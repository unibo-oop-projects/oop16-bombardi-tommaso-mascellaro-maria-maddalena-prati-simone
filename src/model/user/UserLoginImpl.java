package model.user;

import java.util.HashMap;
import java.util.Map;

import model.admin.Pair;
import model.user.interfaces.UserLogin;

public class UserLoginImpl implements UserLogin {
	
	private Map<Pair<String, String>, Pair<String, String>> users;
	
	UserLoginImpl(Map<Pair<String, String>, Pair<String, String>> users){
		this.users = new HashMap<>(users);
	}

	@Override
	public void register(String username, String password, String name, String surname) {
		for (Pair<String, String> p : users.keySet()) {
			if (username.equals(p.getX())) {
				//USERNAME ALREADY EXIST
				throw new UnsupportedOperationException();
			}
		}
		//CREATE NEW USER
		users.put(new Pair<>(username, password), new Pair<>(name, surname));
	}

	public Map<Pair<String, String>, Pair<String, String>> getUsers() {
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

}
